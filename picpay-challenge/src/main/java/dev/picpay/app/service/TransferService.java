package dev.picpay.app.service;


import dev.picpay.app.entity.Transfer;
import dev.picpay.app.entity.Wallet;
import dev.picpay.app.exception.business.transfer.SameWalletTransferException;
import dev.picpay.app.exception.business.user.MerchantCannotTransferException;
import dev.picpay.app.exception.business.wallet.WalletNotFoundException;
import dev.picpay.app.repository.TransferRepository;
import dev.picpay.app.repository.WalletRepository;
import dev.picpay.app.web.dto.TransferRequestDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final WalletRepository walletRepository;
    private final TransferRepository transferRepository;
    private final AuthorizationService authorizationService;

    @Transactional
    public Transfer transfer(TransferRequestDto request) {

        Wallet payer = walletRepository.findById(request.payerId())
                .orElseThrow(() ->
                        new WalletNotFoundException("payer", request.payerId()));

        Wallet payee = walletRepository.findById(request.payeeId())
                .orElseThrow(() ->
                        new WalletNotFoundException("payee", request.payeeId()));

        if (!payer.getUser().canTransfer())
            throw new MerchantCannotTransferException();

        payer.debit(request.amount());
        authorizationService.authorize();
        payee.credit(request.amount());

        Transfer transfer = Transfer.create( payer, payee, request.amount() );
        transferRepository.save(transfer);

        try {
            //notificationService.notify(payee);
        } catch (Exception ignored) {}


        return transfer;
    }
}

