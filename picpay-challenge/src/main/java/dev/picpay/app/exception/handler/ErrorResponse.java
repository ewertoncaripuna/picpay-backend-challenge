package dev.picpay.app.exception.handler;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;

public record ErrorResponse(
        String message,
        int status,
        String path
) {

    public static ErrorResponse of(Exception ex, HttpServletRequest request) {
        return new ErrorResponse(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                request.getRequestURI()
        );
    }
}