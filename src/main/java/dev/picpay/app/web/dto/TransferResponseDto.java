package dev.picpay.app.web.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record TransferResponseDto(

        UUID transferId,
        UUID payer,
        UUID payee,
        BigDecimal amount,
        OffsetDateTime createdAt

) {
}
