package com.oauth.authbackend.exception;

import com.oauth.authbackend.enums.ErrorCode;

public class LockedException extends CodedException {
    public LockedException(String message) {
        super(ErrorCode.LOCKED, message);
    }
}
