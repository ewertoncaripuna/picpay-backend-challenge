package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;
import org.springframework.http.HttpStatus;

import java.util.UUID;

public class SameWalletTransferException extends BusinessException {

    public SameWalletTransferException(UUID walletId) {
        super(ErrorCode.WALLET_EQUAL,"Transfer to the same wallet is not allowed: " + walletId);
    }
}
