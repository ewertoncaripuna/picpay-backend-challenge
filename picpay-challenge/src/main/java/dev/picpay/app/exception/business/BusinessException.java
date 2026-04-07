package dev.picpay.app.exception.business;

import dev.picpay.app.enums.ErrorCode;

public abstract class BusinessException extends RuntimeException {

    private final ErrorCode code;

    protected BusinessException(ErrorCode code, String message) {

        super(message);
        this.code = code;
    }

    public ErrorCode getCode() {
        return code;
    }
}