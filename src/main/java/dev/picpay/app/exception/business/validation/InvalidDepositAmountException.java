package dev.picpay.app.exception.business.validation;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;

public class InvalidDepositAmountException extends BusinessException {

    public InvalidDepositAmountException() {
        super(
                ErrorCode.VALIDATION_ERROR,
                "Deposit amount must be greater than zero"
        );
    }
}