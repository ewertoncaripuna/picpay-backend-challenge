package dev.picpay.app.exception.business.wallet;

import dev.picpay.app.exception.business.BusinessException;

public class InsufficientBalanceException extends BusinessException {

    public InsufficientBalanceException(){
        super("Insufficient balance");
    }

}
