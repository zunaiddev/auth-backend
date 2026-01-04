package com.oauth.authbackend.service;

import com.oauth.authbackend.enums.Purpose;
import com.oauth.authbackend.model.Otp;
import com.oauth.authbackend.model.User;

public interface OtpService {
    Otp generate(User user, Purpose purpose);

    Otp verify(int otp, Purpose purpose);

    void delete(Otp otp);
}
