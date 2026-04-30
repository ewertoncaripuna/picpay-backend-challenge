package dev.picpay.app.enums;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

        EMAIL_ALREADY_EXISTS(HttpStatus.CONFLICT),
        DOCUMENT_ALREADY_EXISTS(HttpStatus.CONFLICT),

        PAYER_REQUIRED(HttpStatus.BAD_REQUEST),
        PAYEE_REQUIRED(HttpStatus.BAD_REQUEST),

        MERCHANT_CANNOT_TRANSFER(HttpStatus.FORBIDDEN),

        WALLET_NOT_FOUND(HttpStatus.NOT_FOUND),

        WALLET_EQUAL(HttpStatus.BAD_REQUEST),

        INSUFFICIENT_BALANCE(HttpStatus.UNPROCESSABLE_ENTITY),

        TRANSFER_UNAUTHORIZED(HttpStatus.FORBIDDEN),

        VALIDATION_ERROR(HttpStatus.BAD_REQUEST),

        INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR);

        private final HttpStatus status;

        ErrorCode(HttpStatus status) {
                this.status = status;
        }

        public HttpStatus getStatus() {
                return status;
        }
}
