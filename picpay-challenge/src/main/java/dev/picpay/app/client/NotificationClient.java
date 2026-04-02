package dev.picpay.app.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class NotificationClient {

    private final RestClient notificationRestClient;

    public void notifyTransfer() {

        notificationRestClient.get()
                .uri("/notify")
                .retrieve()
                .toBodilessEntity();

    }

}