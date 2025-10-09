package by.javaguru.profiler.security.filter;

import by.javaguru.profiler.security.jwt.AccessTokenFactory;
import by.javaguru.profiler.security.util.FilterExceptionHandler;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthorizationFilter extends OncePerRequestFilter {

    private final AccessTokenFactory accessTokenFactory;
    private final FilterExceptionHandler filterExceptionHandler;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = extractBearerToken(request);
        if (token.isEmpty()) {
            filterChain.doFilter(request, response);
            return;
        }
        try {
            Authentication authentication = accessTokenFactory.getAuthentication(token);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            filterExceptionHandler.handleException(e, response);
        }
    }

    private String extractBearerToken(HttpServletRequest request) {
        try {
            return request.getHeader("Authorization").substring("Bearer ".length());
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
