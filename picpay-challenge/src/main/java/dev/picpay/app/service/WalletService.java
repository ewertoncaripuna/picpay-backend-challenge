package dev.picpay.app.service;

import dev.picpay.app.entity.Wallet;
import dev.picpay.app.exception.business.wallet.WalletNotFoundException;
import dev.picpay.app.repository.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;

    public Wallet findById(UUID id) {

        return walletRepository.findById(id)
                .orElseThrow(() ->
                        new WalletNotFoundException("wallet", id)
                );
    }

    public Wallet findPayer(UUID id) {

        return walletRepository.findById(id)
                .orElseThrow(() ->
                        new WalletNotFoundException("payer", id)
                );
    }

    public Wallet findPayee(UUID id) {

        return walletRepository.findById(id)
                .orElseThrow(() ->
                        new WalletNotFoundException("payee", id)
                );
    }


    @Transactional
    public Wallet deposit(UUID walletId, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        Wallet wallet = findById(walletId);

        wallet.credit(amount);

        return wallet;
    }
}