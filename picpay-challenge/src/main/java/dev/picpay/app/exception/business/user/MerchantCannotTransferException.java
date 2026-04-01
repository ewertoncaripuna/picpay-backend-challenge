package dev.picpay.app.exception.business.user;

import dev.picpay.app.exception.business.BusinessException;

public class MerchantCannotTransferException extends BusinessException {

    public MerchantCannotTransferException() {
        super ("Merchant cannot transfer");
    }

}
