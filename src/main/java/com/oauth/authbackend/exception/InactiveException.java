package com.oauth.authbackend.exception;

import com.oauth.authbackend.enums.ErrorCode;

public class InactiveException extends CodedException {
    public InactiveException(String message) {
        super(ErrorCode.INACTIVE, message);
    }
}
