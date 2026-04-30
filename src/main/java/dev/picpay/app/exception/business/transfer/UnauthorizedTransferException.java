package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import org.springframework.http.HttpStatus;

public class UnauthorizedTransferException extends BusinessException {

    public UnauthorizedTransferException(){
        super(ErrorCode.TRANSFER_UNAUTHORIZED, "Unauthorized transfer");
    }
}
