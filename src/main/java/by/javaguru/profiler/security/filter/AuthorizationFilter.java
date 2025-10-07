package by.javaguru.profiler.security.filter;

import by.javaguru.profiler.security.jwt.AccessTokenFactory;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@SuppressWarnings("all")
public class AuthorizationFilter extends OncePerRequestFilter {

    private final AccessTokenFactory accessTokenFactory;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = extractBearerToken(request);
        if (token == null || token.equals("")) {
            filterChain.doFilter(request, response);
            return;
        }
        Authentication authentication = accessTokenFactory.getAuthentication(token);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }

    private String extractBearerToken(HttpServletRequest request) {
        try {
            return request.getHeader("Authorization").substring("Bearer ".length());
        }catch (Exception e) {
            return null;
        }
    }
}
