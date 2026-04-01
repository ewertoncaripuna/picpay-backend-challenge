package dev.picpay.app.repository;

import dev.picpay.app.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    Optional<User> findById(UUID id);

    Optional<User> findByDocument(String document);

    Optional<User> findByEmail(String email);

    User save(User user);

}
