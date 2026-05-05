package dev.picpay.app.service;

import dev.picpay.app.entity.Transfer;
import dev.picpay.app.entity.Wallet;
import dev.picpay.app.event.TransferCreatedEvent;
import dev.picpay.app.exception.business.user.MerchantCannotTransferException;
import dev.picpay.app.exception.business.wallet.WalletNotFoundException;
import dev.picpay.app.repository.TransferRepository;
import dev.picpay.app.repository.WalletRepository;
import dev.picpay.app.web.dto.TransferRequestDto;
import dev.picpay.app.web.dto.TransferResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransferService {

    private final WalletService walletService;
    private final TransferRepository transferRepository;
    private final AuthorizationService authorizationService;
    private final ApplicationEventPublisher eventPublisher;
    private final WalletRepository walletRepository;


    @Transactional
    public TransferResponseDto transfer(TransferRequestDto request, UUID transactionId) {

        List<Wallet> wallets = walletRepository.findAllByIdForUpdate(
                List.of(request.payerId(), request.payeeId())
        );

        Wallet payer = wallets.stream()
                .filter(w -> w.getId().equals(request.payerId()))
                .findFirst()
                .orElseThrow(() -> new WalletNotFoundException("payer", request.payerId()));

        Wallet payee = wallets.stream()
                .filter(w -> w.getId().equals(request.payeeId()))
                .findFirst()
                .orElseThrow(() -> new WalletNotFoundException("payee", request.payeeId()));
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

                    eventPublisher.publishEvent(new TransferCreatedEvent(savedTransfer));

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