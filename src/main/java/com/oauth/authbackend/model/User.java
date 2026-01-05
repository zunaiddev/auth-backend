package com.oauth.authbackend.model;

import com.oauth.authbackend.enums.AuthProvider;
import com.oauth.authbackend.enums.Role;
import com.oauth.authbackend.enums.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = true)
    private String password;

    @Column(nullable = true)
    private String profile;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AuthProvider provider;

    private boolean locked;

    private boolean enabled;

    @Column(nullable = false)
    private Instant createdAt;

    public User(String name, String email, String password, AuthProvider provider) {
        final boolean isAuth = provider == AuthProvider.GOOGLE || provider == AuthProvider.GITHUB;

        this.name = name;
        this.email = email;
        this.password = password;
        this.provider = provider;
        this.role = Role.USER;
        this.status = isAuth ? UserStatus.ACTIVE : UserStatus.UNVERIFIED;
        this.locked = false;
        this.enabled = isAuth;
    }

    @PrePersist
    protected void createdAt() {
        createdAt = Instant.now();
    }
}
