package dev.picpay.app.domain.exception.transfer;

import dev.picpay.app.domain.exception.BusinessException;

public class PayeeWalletRequiredException extends BusinessException {

   public PayeeWalletRequiredException() {
       super("Um credor é necessário para a transferência.");
   }
}
