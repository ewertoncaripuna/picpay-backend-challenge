package dev.picpay.app.exception.business;

public abstract class BusinessException extends RuntimeException {

    public BusinessException (String message){
    super(message);
    }

}