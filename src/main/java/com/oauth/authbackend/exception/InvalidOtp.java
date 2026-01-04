package com.oauth.authbackend.exception;

import com.oauth.authbackend.enums.ErrorCode;

public class InvalidOtp extends CodedException {
    public InvalidOtp(String message) {
        super(ErrorCode.INVALID, message);
    }
}
