package dev.picpay.app.domain.Exception;

public abstract class BusinessException extends RuntimeException {

    public BusinessException (String message){
    super(message);
    }

}