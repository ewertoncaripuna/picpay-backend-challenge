package dev.picpay.app.exception.business.wallet;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;

public class InsufficientBalanceException extends BusinessException {

    public InsufficientBalanceException(){
        super(ErrorCode.INSUFFICIENT_BALANCE,"Insufficient balance");
    }

}
