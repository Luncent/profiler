package by.javaguru.profiler.api.exception;

public class JWTValidationException extends RuntimeException {
    public JWTValidationException(String message, Exception e) {
        super(message, e);
    }
}
