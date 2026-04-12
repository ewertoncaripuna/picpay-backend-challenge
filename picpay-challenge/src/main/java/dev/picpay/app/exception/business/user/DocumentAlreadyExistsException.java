package dev.picpay.app.exception.business.user;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import org.springframework.http.HttpStatus;

public class DocumentAlreadyExistsException extends BusinessException {
    public DocumentAlreadyExistsException(String document) {
        super(ErrorCode.DOCUMENT_ALREADY_EXISTS,"Document already exists: " + document);
    }
}
