package dev.picpay.app.controller;

import dev.picpay.app.web.dto.TransferRequestDto;
import dev.picpay.app.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfer")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<Void> transfer(@RequestBody TransferRequestDto request) {

        transferService.transfer(request);

        return ResponseEntity.ok().build();

    }
}