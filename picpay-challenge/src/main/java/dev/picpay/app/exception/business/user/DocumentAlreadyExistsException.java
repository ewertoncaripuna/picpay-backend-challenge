package dev.picpay.app.exception.business.user;

import dev.picpay.app.exception.business.BusinessException;

public class DocumentAlreadyExistsException extends BusinessException {
    public DocumentAlreadyExistsException(String document) {
        super("Document already exists: " + document);
    }
}
