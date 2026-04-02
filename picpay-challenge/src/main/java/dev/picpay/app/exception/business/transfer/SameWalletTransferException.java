package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.exception.business.BusinessException;

import java.util.UUID;

public class SameWalletTransferException extends BusinessException {

    public SameWalletTransferException(UUID walletId) {
        super("Transfer to the same wallet is not allowed: " + walletId);
    }
}
