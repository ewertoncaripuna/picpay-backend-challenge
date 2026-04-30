package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import org.springframework.http.HttpStatus;

public class AmountPositiveValueException extends BusinessException {

    public AmountPositiveValueException() {
        super(ErrorCode.INSUFFICIENT_BALANCE,"Amount must be positive");
    }

}
