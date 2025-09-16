package by.javaguru.profiler.api.exception;

import java.io.IOException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ImageStorageException extends IOException {

    public ImageStorageException(String message) {
        super(message);
        log.error(message);
    }
}
