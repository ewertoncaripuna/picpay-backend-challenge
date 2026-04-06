package dev.picpay.app.exception.business.user;

import dev.picpay.app.exception.business.BusinessException;

public class EmailAlreadyExistsException extends BusinessException {
    public EmailAlreadyExistsException(String email) {
        super("E-mail already exists");
    }
}
