package dev.picpay.app.exception.business.user;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import org.springframework.http.HttpStatus;

public class MerchantCannotTransferException extends BusinessException {

    public MerchantCannotTransferException() {
        super (ErrorCode.MERCHANT_CANNOT_TRANSFER,"Merchant cannot transfer");
    }

}
