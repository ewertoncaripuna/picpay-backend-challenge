package dev.picpay.app.client;

import dev.picpay.app.web.dto.external.AuthorizationResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class AuthorizationClient {

    private final RestTemplate restTemplate;

    public boolean authorize() {

        ResponseEntity<AuthorizationResponseDto> response =
                restTemplate.getForEntity(
                        "https://util.devi.tools/api/v2/authorize",
                        AuthorizationResponseDto.class
                );

        return response.getBody()
                .data()
                .authorization();
    }
}