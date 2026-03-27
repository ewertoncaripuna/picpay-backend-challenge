package dev.picpay.app.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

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

    @NonNull
    private BigDecimal amount;

    private OffsetDateTime timestamp;



}
