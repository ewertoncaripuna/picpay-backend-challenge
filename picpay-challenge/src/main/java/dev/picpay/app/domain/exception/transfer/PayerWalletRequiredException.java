package dev.picpay.app.domain.exception.transfer;

import dev.picpay.app.domain.exception.BusinessException;

public class PayerWalletRequiredException extends BusinessException {

    public PayerWalletRequiredException() {
        super("Um pagador é necessário para a transferência.");
    }
}
