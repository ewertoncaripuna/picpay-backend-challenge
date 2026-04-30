package dev.picpay.app.exception.business.wallet;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import org.springframework.http.HttpStatus;

public class InsufficientBalanceException extends BusinessException {

    public InsufficientBalanceException(){
        super(ErrorCode.INSUFFICIENT_BALANCE,"Insufficient balance");
    }

}
