package dev.picpay.app.service;

import dev.picpay.app.entity.Transfer;
import dev.picpay.app.client.NotificationClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationClient notificationClient;

    @Override
    public void notifyTransfer(Transfer transfer) {

        try {
            log.info("Enviando notificação da transferência {}", transfer.getId());

            notificationClient.notifyTransfer();

            log.info("Notificação enviada com sucesso {}", transfer.getId());

        } catch (Exception ex) {
            log.error("Erro ao enviar notificação da transferência {}", transfer.getId(), ex);
            throw ex;
        }
    }

}