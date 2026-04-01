package dev.picpay.app.web.dto;

import java.math.BigDecimal;

public record TransferResponseDto(
        BigDecimal amount,
        Long payer,
        Long payee
) {
}