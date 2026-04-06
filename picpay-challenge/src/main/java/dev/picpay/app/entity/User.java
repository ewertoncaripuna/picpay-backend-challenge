package dev.picpay.app.entity;

import dev.picpay.app.enums.UserType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "tb_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, unique = true, length = 18)
    private String document;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @OneToOne (cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "user")
    private Wallet wallet;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserType type;

    @CreationTimestamp
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    private OffsetDateTime updatedAt;

    public static User create(
            String name,
            String document,
            String email,
            String password,
            UserType type
    ) {

        User user = new User();

        user.name = name;
        user.document = document;
        user.email = email;
        user.password = password;
        user.type = type;

        return user;
    }

    public void assignWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    public boolean canTransfer() {
        return this.type == UserType.COMMON;
    }

}