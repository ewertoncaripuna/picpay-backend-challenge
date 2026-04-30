package dev.picpay.app.controller;

import dev.picpay.app.web.dto.CreateUserRequestDto;
import dev.picpay.app.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<Void> createUser(
            @RequestBody @Valid CreateUserRequestDto request
    ) {

        userService.createUser(request);

        return ResponseEntity.ok().build();
    }
}