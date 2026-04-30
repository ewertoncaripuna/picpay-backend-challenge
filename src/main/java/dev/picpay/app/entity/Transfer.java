package dev.picpay.app.entity;

import dev.picpay.app.exception.business.transfer.AmountPositiveValueException;
import dev.picpay.app.exception.business.transfer.PayeeWalletRequiredException;
import dev.picpay.app.exception.business.transfer.PayerWalletRequiredException;
import dev.picpay.app.exception.business.transfer.SameWalletTransferException;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table( name = "tb_transfer",
        uniqueConstraints = {
        @UniqueConstraint(name = "uk_transaction_id", columnNames = "transaction_id")
})
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn( name = "payer_wallet_id" )
    private Wallet payer;

    @ManyToOne(optional = false)
    @JoinColumn( name = "payee_wallet_id" )
    private Wallet payee;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private OffsetDateTime createdAt;

    @Column(unique = true, nullable = false,name="transaction_id")
    private UUID transactionId;



    public static Transfer create(Wallet payer, Wallet payee, BigDecimal amount, UUID transactionId) {

        if (payer == null)
            throw new PayerWalletRequiredException();

        if (payee == null)
            throw new PayeeWalletRequiredException();

        if (amount == null || amount.signum() <= 0)
            throw new AmountPositiveValueException();

        if (transactionId == null)
            throw new IllegalArgumentException("transactionId cannot be null or blank");

        if (payer.equals(payee)) {
            throw new SameWalletTransferException(payer.getId());
        }

        Transfer transfer = new Transfer();

        transfer.payer = payer;
        transfer.payee = payee;
        transfer.amount = amount;
        transfer.transactionId = transactionId;

        return transfer;
    }


    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass())
            return false;

        Transfer transfer = (Transfer) o;

        return id != null && id.equals(transfer.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
