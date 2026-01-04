package com.oauth.authbackend.repository;

import com.oauth.authbackend.model.Otp;
import com.oauth.authbackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Integer> {
    Optional<Otp> findByUser(User user);

    Optional<Otp> findByOtp(int otp);
}