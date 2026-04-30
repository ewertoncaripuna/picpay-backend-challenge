package dev.picpay.app.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class AuthorizationClientConfig {

    @Bean
    public RestClient authorizationRestClient() {

        return RestClient.builder()
                .baseUrl("https://util.devi.tools/api/v2")
                .build();

    }

}

