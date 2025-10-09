package by.javaguru.profiler.security.filter;

import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.security.dto.AuthResponse;
import by.javaguru.profiler.security.dto.AuthRequest;
import by.javaguru.profiler.security.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.io.PrintWriter;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthenticationFilter extends OncePerRequestFilter {

    private final ObjectMapper objectMapper;
    private final AuthService securityAuthService;
    @SuppressWarnings("FieldMayBeFinal")
    private RequestMatcher requestMatcher = new AntPathRequestMatcher("/auth/login", "POST");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException {
        if (!requestMatcher.matches(request)) {
            filterChain.doFilter(request, response);
            return;
        }
        AuthRequest authRequest = extractAuthDataFromRequest(request);
        AuthResponse authResponse = securityAuthService.authenticate(authRequest);
        writeResponse(response, authResponse);
    }

    private void writeResponse(HttpServletResponse response, AuthResponse authResponse) throws IOException {
        response.setContentType("application/json");
        String responseBody = objectMapper.writeValueAsString(authResponse);
        try(PrintWriter printWriter = response.getWriter()){
            printWriter.write(responseBody);
        }
    }

    private AuthRequest extractAuthDataFromRequest(HttpServletRequest request) {
        try {
            return objectMapper.readValue(request.getReader(), AuthRequest.class);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new BadRequestException("Wrong request format");
        }
    }
}
