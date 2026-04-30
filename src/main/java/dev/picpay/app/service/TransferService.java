package dev.picpay.app.service;

import dev.picpay.app.entity.Transfer;
import dev.picpay.app.entity.Wallet;
import dev.picpay.app.exception.business.user.MerchantCannotTransferException;
import dev.picpay.app.repository.TransferRepository;
import dev.picpay.app.web.dto.TransferRequestDto;
import dev.picpay.app.web.dto.TransferResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransferService {

    private final WalletService walletService;
    private final TransferRepository transferRepository;
    private final AuthorizationService authorizationService;
    private final NotificationService notificationService;

    @Transactional
    public TransferResponseDto transfer(TransferRequestDto request, UUID transactionId) {

        Wallet payer = walletService.findOrThrow(request.payerId(), "payer");
        Wallet payee = walletService.findOrThrow(request.payeeId(), "payee");

        if (!payer.getUser().canTransfer()) {
            throw new MerchantCannotTransferException();
        }

        authorizationService.authorize();

        return transferRepository.findByTransactionId(transactionId)
                .map(this::mapToResponse)
                .orElseGet(() -> {

                    payer.debit(request.amount());
                    payee.credit(request.amount());

                    Transfer transfer = Transfer.create(
                            payer,
                            payee,
                            request.amount(),
                            transactionId
                    );

                    Transfer savedTransfer = transferRepository.saveAndFlush(transfer);

                    try {
                        notificationService.notifyTransfer(savedTransfer);
                    } catch (Exception ex) {
                        log.warn(
                                "Notification failed but transfer completed. transferId={}",
                                savedTransfer.getId()
                        );
                    }

                    return mapToResponse(savedTransfer);
                });
    }



    private TransferResponseDto mapToResponse(Transfer transfer) {
        return new TransferResponseDto(
                transfer.getId(),
                transfer.getPayer().getId(),
                transfer.getPayee().getId(),
                transfer.getAmount(),
                transfer.getCreatedAt()
        );
    }
}