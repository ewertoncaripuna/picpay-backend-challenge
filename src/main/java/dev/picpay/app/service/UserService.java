package dev.picpay.app.service;

import dev.picpay.app.exception.business.user.DocumentAlreadyExistsException;
import dev.picpay.app.exception.business.user.EmailAlreadyExistsException;
import dev.picpay.app.web.dto.CreateUserRequestDto;
import dev.picpay.app.entity.User;
import dev.picpay.app.entity.Wallet;
import dev.picpay.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public void createUser(CreateUserRequestDto request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(request.email());
        }

        if (userRepository.existsByDocument(request.document())) {
            throw new DocumentAlreadyExistsException(request.document());
        }

        User user = User.create(
                request.name(),
                request.document(),
                request.email(),
                request.password(),
                request.type()
        );

        Wallet wallet = new Wallet(user);

        user.assignWallet(wallet);

        userRepository.save(user);
    }
}