package dev.picpay.app.domain.repository;

import dev.picpay.app.domain.entity.Wallet;

import java.util.Optional;
import java.util.UUID;

public interface WalletRepository {

    Optional<Wallet> findById(UUID id);

    Optional<Wallet> findByUserId(UUID userId);

    Wallet save(Wallet wallet);

}
