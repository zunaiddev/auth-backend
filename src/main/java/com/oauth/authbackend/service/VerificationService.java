package com.oauth.authbackend.service;

import com.oauth.authbackend.dto.AuthRes;

public interface VerificationService {
    AuthRes verifyEmail(int otp);
}
