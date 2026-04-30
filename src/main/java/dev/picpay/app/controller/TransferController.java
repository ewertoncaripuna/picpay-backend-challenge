package dev.picpay.app.controller;

import dev.picpay.app.web.dto.TransferRequestDto;
import dev.picpay.app.service.TransferService;
import dev.picpay.app.web.dto.TransferResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/transfer")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponseDto> transfer(
            @RequestHeader("Idempotency-Key") UUID idempotencyKey,
            @Valid
            @RequestBody TransferRequestDto request
    ) {
        return ResponseEntity.ok(
                transferService.transfer(request, idempotencyKey)
        );
    }
}

