package dev.picpay.app.controller;

import dev.picpay.app.entity.Wallet;
import dev.picpay.app.service.WalletService;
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
    public ResponseEntity<Wallet> getWallet(@PathVariable UUID id) {

        Wallet wallet = walletService.findById(id);

        return ResponseEntity.ok(wallet);
    }
}