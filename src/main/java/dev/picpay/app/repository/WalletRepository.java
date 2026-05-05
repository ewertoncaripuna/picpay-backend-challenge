package dev.picpay.app.repository;

import dev.picpay.app.entity.Wallet;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WalletRepository extends JpaRepository<Wallet, UUID> {

    Optional<Wallet> findById(UUID id);

    Optional<Wallet> findByUserId(UUID userId);

    Wallet save(Wallet wallet);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT w FROM Wallet w
    JOIN FETCH w.user
    WHERE w.id IN :ids
""")
    List<Wallet> findAllByIdForUpdate(List<UUID> ids);

}
