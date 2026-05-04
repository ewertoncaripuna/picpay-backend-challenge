package dev.picpay.app.event.listener;

import dev.picpay.app.client.NotificationClient;
import dev.picpay.app.entity.Transfer;
import dev.picpay.app.event.TransferCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationListener {

    private final NotificationClient notificationClient;

    @EventListener
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onTransferCreated(TransferCreatedEvent event) {

        Transfer transfer = event.getTransfer();

        try {
            log.info("Enviando notificação da transferência {}", transfer.getId());

            notificationClient.notifyTransfer();

            log.info("Notificação enviada com sucesso {}", transfer.getId());

        } catch (Exception ex) {
            log.warn("Falha na notificação, mas a transferência já foi concluída {}", transfer.getId());
        }
    }
}