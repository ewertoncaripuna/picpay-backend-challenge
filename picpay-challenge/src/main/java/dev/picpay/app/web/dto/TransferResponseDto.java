package dev.picpay.app.web.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferResponseDto(
        BigDecimal amount,
        UUID payer,
        UUID payee
) {
}