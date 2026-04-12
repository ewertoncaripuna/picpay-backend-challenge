package dev.picpay.app.service;


import dev.picpay.app.entity.Transfer;
import dev.picpay.app.entity.Wallet;
import dev.picpay.app.exception.business.user.MerchantCannotTransferException;
import dev.picpay.app.repository.TransferRepository;
import dev.picpay.app.web.dto.TransferRequestDto;
import dev.picpay.app.web.dto.TransferResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final WalletService walletService;
    private final TransferRepository transferRepository;
    private final AuthorizationService authorizationService;
    private final NotificationService notificationService;

    @Transactional
    public TransferResponseDto transfer(TransferRequestDto request) {

        Wallet payer = walletService.findPayer(request.payerId());

        Wallet payee = walletService.findPayee(request.payeeId());

        if (!payer.getUser().canTransfer())
            throw new MerchantCannotTransferException();

        payer.debit(request.amount());
        authorizationService.authorize();
        payee.credit(request.amount());

        Transfer transfer = Transfer.create( payer, payee, request.amount() );
        transferRepository.save(transfer);

        try {
           notificationService.notifyTransfer(transfer);
        } catch (Exception ignored) {}

        return new TransferResponseDto(
                transfer.getId(),
                payer.getId(),
                payee.getId(),
                transfer.getAmount(),
                transfer.getCreatedAt()
        );
    }
}

