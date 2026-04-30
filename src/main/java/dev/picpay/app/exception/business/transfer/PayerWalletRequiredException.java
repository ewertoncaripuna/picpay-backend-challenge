package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import org.springframework.http.HttpStatus;

public class PayerWalletRequiredException extends BusinessException {

    public PayerWalletRequiredException() {
        super(ErrorCode.PAYER_REQUIRED,"Payer wallet required");
    }
}
