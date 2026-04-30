package dev.picpay.app.repository;

import dev.picpay.app.entity.Wallet;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WalletRepository extends JpaRepository<Wallet, UUID> {

    @EntityGraph(attributePaths = {"user"})
    Optional<Wallet> findById(UUID id);

    Optional<Wallet> findByUserId(UUID userId);

    Wallet save(Wallet wallet);

}
