package com.oauth.authbackend.exception;

import com.oauth.authbackend.enums.ErrorCode;

public class UserAlreadyVerified extends CodedException {
    public UserAlreadyVerified(String message) {
        super(ErrorCode.Verified, message);
    }
}
