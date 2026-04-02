package dev.picpay.app.repository;

import dev.picpay.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findById(UUID id);

    Optional<User> findByDocument(String document);

    Optional<User> findByEmail(String email);

    User save(User user);

}
