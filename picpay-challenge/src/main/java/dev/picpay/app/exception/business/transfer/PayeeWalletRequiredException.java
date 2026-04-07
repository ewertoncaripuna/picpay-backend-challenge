package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.enums.ErrorCode;
import dev.picpay.app.exception.business.BusinessException;

public class PayeeWalletRequiredException extends BusinessException {

   public PayeeWalletRequiredException() {
       super(ErrorCode.PAYEE_REQUIRED,"Payee wallet required");
   }

}
