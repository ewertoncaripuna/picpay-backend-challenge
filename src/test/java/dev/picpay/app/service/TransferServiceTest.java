package dev.picpay.app.service;

import dev.picpay.app.entity.User;
import dev.picpay.app.entity.Wallet;
import dev.picpay.app.event.TransferCreatedEvent;
import dev.picpay.app.repository.TransferRepository;
import dev.picpay.app.web.dto.TransferRequestDto;
import dev.picpay.app.web.dto.TransferResponseDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @InjectMocks
    private TransferService transferService;

    @Mock
    private WalletService walletService;

    @Mock
    private TransferRepository transferRepository;

    @Mock
    private AuthorizationService authorizationService;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @Test
    void shouldTransferSuccessfully() {

        // arrange
        UUID transactionId = UUID.randomUUID();

        TransferRequestDto request = new TransferRequestDto(
                new BigDecimal("100"),
                UUID.randomUUID(),
                UUID.randomUUID()
        );

        Wallet payer = mock(Wallet.class);
        Wallet payee = mock(Wallet.class);

        User payerUser = mock(User.class);

        when(walletService.findOrThrow(request.payerId(), "payer"))
                .thenReturn(payer);

        when(walletService.findOrThrow(request.payeeId(), "payee"))
                .thenReturn(payee);

        when(payer.getUser()).thenReturn(payerUser);
        when(payerUser.canTransfer()).thenReturn(true);

        when(transferRepository.findByTransactionId(transactionId))
                .thenReturn(Optional.empty());

        when(transferRepository.saveAndFlush(any()))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // act
        TransferResponseDto response =
                transferService.transfer(request, transactionId);

        // assert
        verify(authorizationService).authorize();
        verify(payer).debit(request.amount());
        verify(payee).credit(request.amount());

        ArgumentCaptor<TransferCreatedEvent> captor =
                ArgumentCaptor.forClass(TransferCreatedEvent.class);

        verify(eventPublisher).publishEvent(captor.capture());

        TransferCreatedEvent event = captor.getValue();

        assertNotNull(event);

        assertNotNull(response);
    }

}