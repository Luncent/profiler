package by.javaguru.profiler.security.service;

import by.javaguru.profiler.security.dto.UserAuthResponse;
import by.javaguru.profiler.security.dto.UserLoginDto;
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

    public UserAuthResponse authenticate(UserLoginDto userLoginDto) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(userLoginDto.email(), userLoginDto.password());
        authentication = authenticationManager.authenticate(authentication);
        String accessToken = accessTokenFactory.createAccessToken(authentication);
        return new UserAuthResponse(authentication.getName(), accessToken);
    }

}
