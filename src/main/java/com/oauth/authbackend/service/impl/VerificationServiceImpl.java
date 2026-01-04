package com.oauth.authbackend.service.impl;

import com.oauth.authbackend.dto.AuthRes;
import com.oauth.authbackend.enums.Purpose;
import com.oauth.authbackend.enums.UserStatus;
import com.oauth.authbackend.model.Otp;
import com.oauth.authbackend.model.User;
import com.oauth.authbackend.service.OtpService;
import com.oauth.authbackend.service.UserService;
import com.oauth.authbackend.service.VerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerificationServiceImpl implements VerificationService {
    private final OtpService otpService;
    private final UserService userService;

    @Override
    public AuthRes verifyEmail(int otp) {
        Otp persisted = otpService.verify(otp, Purpose.VERIFICATION);

        User user = persisted.getUser();
        user.setEnabled(true);
        user.setStatus(UserStatus.ACTIVE);
        userService.update(user);

        otpService.delete(persisted);

        return null;
    }
}
