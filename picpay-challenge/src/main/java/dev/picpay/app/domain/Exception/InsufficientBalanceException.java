package dev.picpay.app.domain.Exception;

public class InsufficientBalanceException extends BusinessException{

    public InsufficientBalanceException(){
        super("Saldo Insuficiente");
    }

}
