package com.oauth.authbackend.service;

import com.oauth.authbackend.dto.*;

public interface AuthService {
    AuthRes googleAuth(String code);

    SignupRes signup(SignupReq req);

    AuthRes login(LoginReq req);

    ResendOtpRes resendOtp(String email);
}
