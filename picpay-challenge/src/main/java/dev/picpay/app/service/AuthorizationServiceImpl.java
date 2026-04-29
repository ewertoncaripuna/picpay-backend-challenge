package dev.picpay.app.service;

import dev.picpay.app.client.AuthorizationClient;
import dev.picpay.app.exception.business.transfer.UnauthorizedTransferException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthorizationServiceImpl implements AuthorizationService {

    private final AuthorizationClient authorizationClient;

    @Override
    public void authorize() {

        boolean authorized = authorizationClient.authorize();

        if (!authorized) {
            log.warn("Transfer not authorized by external service");
            throw new UnauthorizedTransferException();
        }

        log.info("Transfer authorized by external service");
    }
}