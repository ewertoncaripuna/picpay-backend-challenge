package dev.picpay.app.exception.business.wallet;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;

import java.util.UUID;

public class WalletNotFoundException extends BusinessException {


    public WalletNotFoundException(String type, UUID walletId) {
        super(ErrorCode.WALLET_NOT_FOUND,type + " wallet not found for id: " + walletId);
    }
}

