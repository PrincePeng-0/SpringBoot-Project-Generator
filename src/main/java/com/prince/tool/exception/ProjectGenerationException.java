package com.prince.tool.exception;
import lombok.Getter;

@Getter
public class ProjectGenerationException extends RuntimeException {
    private final String details;

    public ProjectGenerationException(String message) {
        super(message);
        this.details = null;
    }

    public ProjectGenerationException(String message, String details) {
        super(message);
        this.details = details;
    }

    public ProjectGenerationException(String message, Throwable cause) {
        super(message, cause);
        this.details = cause.getMessage();
    }

    public ProjectGenerationException(String message, String details, Throwable cause) {
        super(message, cause);
        this.details = details;
    }
}
