package by.javaguru.profiler.security.filter;

import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.security.dto.UserAuthResponse;
import by.javaguru.profiler.security.dto.UserLoginDto;
import by.javaguru.profiler.security.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.io.PrintWriter;

@Component
@RequiredArgsConstructor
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
        UserLoginDto userLoginDto = extractUserLoginDataFromRequest(request);
        UserAuthResponse authResponse = securityAuthService.authenticate(userLoginDto);
        writeResponse(response, authResponse);
    }

    private void writeResponse(HttpServletResponse response, UserAuthResponse authResponse) throws IOException {
        response.setContentType("application/json");
        String responseBody = objectMapper.writeValueAsString(authResponse);
        try(PrintWriter printWriter = response.getWriter()){
            printWriter.write(responseBody);
        }
    }

    private UserLoginDto extractUserLoginDataFromRequest(HttpServletRequest request) {
        try {
            return objectMapper.readValue(request.getReader(), UserLoginDto.class);
        } catch (Exception e) {
            throw new BadRequestException("Wrong request format");
        }
    }
}
