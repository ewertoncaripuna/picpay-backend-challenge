package dev.picpay.app.service;

import dev.picpay.app.client.AuthorizationClient;
import dev.picpay.app.exception.business.transfer.UnauthorizedTransferException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorizationServiceImpl implements AuthorizationService {

    private final AuthorizationClient authorizationClient;

    @Override
    public void authorize() {

        //boolean authorized = authorizationClient.authorize();

       // if (!authorized) {
            throw new UnauthorizedTransferException();
        //}

    }
}