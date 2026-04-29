package dev.picpay.app.controller;

import dev.picpay.app.web.dto.TransferRequestDto;
import dev.picpay.app.service.TransferService;
import dev.picpay.app.web.dto.TransferResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfer")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponseDto> transfer( @RequestBody @Valid TransferRequestDto request )
    {
        TransferResponseDto response = transferService.transfer(request);
        return ResponseEntity.ok(response);
    }
}

