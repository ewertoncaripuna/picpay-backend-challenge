package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.exception.business.BusinessException;

public class PayerWalletRequiredException extends BusinessException {

    public PayerWalletRequiredException() {
        super("Payer wallet required");
    }
}
