package dev.picpay.app.service;


import dev.picpay.app.entity.Transfer;
import dev.picpay.app.entity.Wallet;
import dev.picpay.app.exception.business.user.MerchantCannotTransferException;
import dev.picpay.app.exception.business.wallet.WalletNotFoundException;
import dev.picpay.app.repository.TransferRepository;
import dev.picpay.app.repository.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final WalletRepository walletRepository;
    private final TransferRepository transferRepository;

    @Transactional
    public Transfer transfer( UUID payerId, UUID payeeId, BigDecimal amount ) {

        Wallet payer = walletRepository.findById(payerId).orElseThrow(WalletNotFoundException::new);

        Wallet payee = walletRepository.findById(payeeId).orElseThrow(WalletNotFoundException::new);

        if (!payer.getUser().canTransfer())
            throw new MerchantCannotTransferException();

        //authorizationService.authorize();
        payer.debit(amount);
        payee.credit(amount);

        Transfer transfer = Transfer.create( payer, payee, amount );
        transferRepository.save(transfer);

        try {
            //notificationService.notify(payee);
        } catch (Exception ignored) {}


        return transfer;
    }
}

