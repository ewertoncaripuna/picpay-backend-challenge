package dev.picpay.app.exception.handler;
import dev.picpay.app.enums.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(

        LocalDateTime timestamp,
        int status,
        String error,
        ErrorCode code,
        List<String> messages,
        String path

) {

    public static ErrorResponse of(
            String error,
            ErrorCode code,
            List<String> messages,
            HttpStatus status,
            HttpServletRequest request
    ) {

        return new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                error,
                code,
                messages,
                request.getRequestURI()
        );
    }

}

