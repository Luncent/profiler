package by.javaguru.profiler.security.service;

import by.javaguru.profiler.security.dto.AuthResponse;
import by.javaguru.profiler.security.dto.AuthRequest;
import by.javaguru.profiler.security.jwt.AccessTokenFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service("securityAuthService")
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final AccessTokenFactory accessTokenFactory;

    public AuthResponse authenticate(AuthRequest authRequest) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(authRequest.email(), authRequest.password());
        authentication = authenticationManager.authenticate(authentication);
        String accessToken = accessTokenFactory.createAccessToken(authentication);
        return new AuthResponse(authentication.getName(), accessToken);
    }

}
