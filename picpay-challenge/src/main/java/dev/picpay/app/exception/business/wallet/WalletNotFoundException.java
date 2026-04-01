package dev.picpay.app.exception.business.wallet;
import dev.picpay.app.exception.business.BusinessException;

public class WalletNotFoundException extends BusinessException {

    public WalletNotFoundException() {
        super("Wallet not found");
    }
}