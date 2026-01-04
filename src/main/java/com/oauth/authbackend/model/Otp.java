package com.oauth.authbackend.model;

import com.oauth.authbackend.enums.Purpose;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Otp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    private User user;

    @Column(nullable = false)
    private Integer otp;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Purpose purpose;

    @Column(nullable = false)
    private LocalDateTime expiry;

    public Otp(User user, int otp, Purpose purpose) {
        this.user = user;
        this.otp = otp;
        this.purpose = purpose;
    }

    @PrePersist
    protected void setExpiry() {
        expiry = LocalDateTime.now().plusMinutes(10);
    }
}
