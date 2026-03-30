package dev.picpay.app.domain.exception;

public class InsufficientBalanceException extends BusinessException{

    public InsufficientBalanceException(){
        super("Saldo Insuficiente");
    }

}
