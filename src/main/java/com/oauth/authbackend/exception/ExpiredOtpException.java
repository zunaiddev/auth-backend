package com.oauth.authbackend.exception;

import com.oauth.authbackend.enums.ErrorCode;

public class ExpiredOtpException extends CodedException {
    public ExpiredOtpException(String message) {
        super(ErrorCode.EXPIRED, message);
    }
}
