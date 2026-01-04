package com.oauth.authbackend.service.impl;

import com.oauth.authbackend.enums.Purpose;
import com.oauth.authbackend.exception.ExpiredOtpException;
import com.oauth.authbackend.exception.InactiveException;
import com.oauth.authbackend.model.Otp;
import com.oauth.authbackend.model.User;
import com.oauth.authbackend.repository.OtpRepository;
import com.oauth.authbackend.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {
    private final OtpRepository repo;
    private final Random random = new Random();

    @Override
    public Otp generate(User user, Purpose purpose) {
        return repo.findByUser(user).orElse(new Otp(user, generateOtp(), purpose));
    }

    @Override
    public Otp verify(int otp, Purpose purpose) {
        Otp persisted = repo.findByOtp(otp)
                .orElseThrow(() -> new InactiveException("Invalid OTP"));

        if (persisted.getExpiry().isBefore(LocalDateTime.now())) {
            throw new ExpiredOtpException("OTP Expired");
        }

        if (!persisted.getPurpose().equals(purpose)) {
            throw new InactiveException("OTP is not for this purpose");
        }

        return persisted;
    }

    @Override
    public void delete(Otp otp) {
        repo.delete(otp);
    }

    private int generateOtp() {
        return random.nextInt(10_00_00, 999999);
    }
}
