package dev.picpay.app.controller;

import dev.picpay.app.entity.Wallet;
import dev.picpay.app.service.WalletService;
import dev.picpay.app.web.dto.DepositRequestDto;
import dev.picpay.app.web.dto.WalletResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping("/{id}")
    public ResponseEntity<WalletResponseDto> getWallet(@PathVariable UUID id) {

        Wallet wallet = walletService.findById(id);

        return ResponseEntity.ok(
                new WalletResponseDto(
                        wallet.getId(),
                        wallet.getBalance()
                )
        );
    }

    @PostMapping("/deposit")
    public ResponseEntity<WalletResponseDto> deposit(
            @RequestBody DepositRequestDto request
    ) {

        Wallet wallet = walletService.deposit(
                request.walletId(),
                request.amount()
        );

        return ResponseEntity.ok(
                new WalletResponseDto(
                        wallet.getId(),
                        wallet.getBalance()
                )
        );
    }
}