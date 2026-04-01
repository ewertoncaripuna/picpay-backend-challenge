package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.exception.business.BusinessException;

public class AmountPositiveValueException extends BusinessException {

    public AmountPositiveValueException() {
        super("Amount must be positive");
    }

}
