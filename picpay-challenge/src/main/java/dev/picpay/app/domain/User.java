package dev.picpay.app.domain;

import dev.picpay.app.enums.UserType;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String cpf;

    @NonNull
    @Column(nullable = false)
    private String email;

    @NonNull
    @Column(nullable = false)
    private String password;

    @OneToOne (cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "user")
    private Wallet wallet;

    @Enumerated(EnumType.STRING)
    private UserType type;

}