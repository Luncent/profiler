package by.javaguru.profiler.security.util;

import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.api.exception.JWTValidationException;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.Arrays;

public enum FilterException {
    BAD_REQUEST_EXCEPTION(BadRequestException.class, HttpStatus.BAD_REQUEST),
    JWT_VALIDATION_EXCEPTION(JWTValidationException.class, HttpStatus.UNAUTHORIZED),;

    private Class<?> exceptionClass;
    @Getter
    private HttpStatus httpStatus;

    FilterException(Class<?> exceptionClass, HttpStatus httpStatus) {
        this.exceptionClass = exceptionClass;
        this.httpStatus = httpStatus;
    }

    public static HttpStatus getHttpStatusByExceptionClass(Class<?> exceptionClass) {
        return Arrays.stream(FilterException.values())
                .filter(ex -> ex.exceptionClass == exceptionClass)
                .findFirst()
                .orElseThrow(RuntimeException::new)
                .getHttpStatus();
    }
}
