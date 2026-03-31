package dev.picpay.app.domain.repository;

import dev.picpay.app.domain.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    Optional<User> findById(UUID id);

    Optional<User> findByDocument(String document);

    Optional<User> findByEmail(String email);

    User save(User user);

}
