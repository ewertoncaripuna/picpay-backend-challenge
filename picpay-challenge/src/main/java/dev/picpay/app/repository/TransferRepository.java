package dev.picpay.app.repository;

import dev.picpay.app.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TransferRepository  extends JpaRepository<Transfer, UUID> {

    Transfer save( Transfer transfer);

    Optional<Transfer> findByTransactionId(UUID transactionId);
}
