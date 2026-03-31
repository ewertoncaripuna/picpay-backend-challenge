package dev.picpay.app.domain.exception.wallet;

import dev.picpay.app.domain.exception.BusinessException;

public class InsufficientBalanceException extends BusinessException {

    public InsufficientBalanceException(){
        super("Saldo Insuficiente");
    }

}
