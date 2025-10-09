package by.javaguru.profiler.security.jwt;

import by.javaguru.profiler.api.exception.JWTValidationException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

import static io.jsonwebtoken.io.Decoders.BASE64;
import static io.jsonwebtoken.security.Keys.hmacShaKeyFor;
import static java.util.stream.Collectors.toList;

@Component
@RequiredArgsConstructor
public class AccessTokenFactoryImpl implements AccessTokenFactory {

    @Value("${security.dont-touch}")
    private String key;

    @Value("${security.expiration-millis}")
    private Integer ttlInMillis;

    private SecretKey encryptionKey;

    @PostConstruct
    public void init() {
        encryptionKey = hmacShaKeyFor(BASE64.decode(key));
    }

    @Override
    public String createAccessToken(Authentication authentication) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + ttlInMillis);

        return Jwts.builder()
                .subject(authentication.getName())
                .claim("authorities", authentication.getAuthorities())
                .issuedAt(now)
                .issuer("profiler service")
                .expiration(expiryDate)
                .signWith(encryptionKey)
                .compact();
    }

    @Override
    @SuppressWarnings("unchecked")
    public Authentication getAuthentication(String accessToken) {
        Jws<Claims> jws = parseJwt(accessToken);

        String username = jws.getPayload().getSubject();
        List<LinkedHashMap<String, String>> authoritiesRaw = (List<LinkedHashMap<String, String>>) jws.getPayload().get("authorities");
        List<GrantedAuthority> authorities = authoritiesRaw.stream()
                .map(authority -> new SimpleGrantedAuthority(authority.get("authority")))
                .collect(toList());
        return new UsernamePasswordAuthenticationToken(username, null, authorities);
    }

    private Jws<Claims> parseJwt(String accessToken) {
        try {
            return Jwts.parser()
                    .verifyWith(encryptionKey)
                    .build()
                    .parseSignedClaims(accessToken);
        } catch (Exception e) {
            throw new JWTValidationException("Token validation error: "+ e.getMessage(), e);
        }
    }
}
