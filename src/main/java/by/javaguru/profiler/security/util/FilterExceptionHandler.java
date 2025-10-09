package by.javaguru.profiler.security.util;

import by.javaguru.profiler.api.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.Writer;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import static by.javaguru.profiler.persistence.util.PersistenceConstants.EUROPE_MINSK;

@Component
@RequiredArgsConstructor
@Slf4j
public class FilterExceptionHandler {

    private final ObjectMapper objectMapper;

    public void handleException(Exception ex, HttpServletResponse response) throws IOException {
        log.error(ex.getMessage(), ex);

        response.setContentType("application/json");
        HttpStatus errorStatus = FilterException.getHttpStatusByExceptionClass(ex.getClass());
        response.setStatus(errorStatus.value());

        ErrorResponse errorResponse = new ErrorResponse(
                errorStatus.value(),
                ex.getMessage(),
                ZonedDateTime.now().withZoneSameInstant(ZoneId.of(EUROPE_MINSK)));
        try(Writer writer = response.getWriter()){
            writer.write(objectMapper.writeValueAsString(errorResponse));
        }
    }

}
