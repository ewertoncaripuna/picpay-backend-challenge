package dev.picpay.app.exception.handler;


import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(
            BusinessException ex,
            HttpServletRequest request
    ) {

        ErrorResponse error = ErrorResponse.of(
                ex.getStatus().getReasonPhrase(),
                ex.getCode(),
                List.of(ex.getMessage()),
                ex.getStatus(),
                request
        );

        return ResponseEntity.status(ex.getStatus()).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {

        List<String> messages = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField() + ": " + error.getDefaultMessage()
                )
                .toList();

        ErrorResponse error = ErrorResponse.of(
                "Validation Error", ErrorCode.VALIDATION_ERROR,
                messages,
                HttpStatus.BAD_REQUEST,
                request
        );

        return ResponseEntity.badRequest().body(error);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex,
            HttpServletRequest request
    ) {

        ErrorResponse error = ErrorResponse.of(
                "Internal Server Error", ErrorCode.INTERNAL_ERROR,
                List.of("Unexpected error occurred"),
                HttpStatus.INTERNAL_SERVER_ERROR,
                request
        );

        return ResponseEntity.internalServerError().body(error);
    }


}