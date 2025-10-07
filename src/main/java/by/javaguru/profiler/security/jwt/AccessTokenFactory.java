package by.javaguru.profiler.security.jwt;

import org.springframework.security.core.Authentication;

public interface AccessTokenFactory {

    String createAccessToken(Authentication authentication);

    Authentication getAuthentication(String accessToken);

    boolean validateAccessToken(String accessToken);

}
