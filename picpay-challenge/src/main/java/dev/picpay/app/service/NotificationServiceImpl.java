package dev.picpay.app.service;

import dev.picpay.app.entity.Transfer;
import dev.picpay.app.client.NotificationClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationClient notificationClient;

    @Override
    public void notifyTransfer(Transfer transfer) {

        notificationClient.notifyTransfer();

    }

}