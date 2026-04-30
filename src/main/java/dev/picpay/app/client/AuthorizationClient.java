package dev.picpay.app.client;

import dev.picpay.app.web.dto.external.AuthorizationResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class AuthorizationClient {

    private final RestClient authorizationRestClient;

    public boolean authorize() {

        try {

            AuthorizationResponseDto response =
                    authorizationRestClient.get()
                            .uri("/authorize")
                            .retrieve()
                            .body(AuthorizationResponseDto.class);

            return response != null &&
                    response.data() != null &&
                    response.data().authorization();

        } catch (Exception ex) {

            return false;

        }
    }
}
