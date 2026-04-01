package dev.picpay.app.exception.business.transfer;

import dev.picpay.app.exception.business.BusinessException;

public class PayeeWalletRequiredException extends BusinessException {

   public PayeeWalletRequiredException() {
       super("Um credor é necessário para a transferência.");
   }

}
