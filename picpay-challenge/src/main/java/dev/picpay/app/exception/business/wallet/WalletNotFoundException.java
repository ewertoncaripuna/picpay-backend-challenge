package dev.picpay.app.exception.business.wallet;

import dev.picpay.app.exception.business.BusinessException;

import java.util.UUID;

public class WalletNotFoundException extends BusinessException {

    public WalletNotFoundException(String type, UUID walletId) {
        super(type + " wallet not found: " + walletId);
    }
}