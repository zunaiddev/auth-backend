package com.oauth.authbackend.exception;

import com.oauth.authbackend.enums.ErrorCode;

public class ConflictException extends CodedException {
    public ConflictException(String message) {
        super(ErrorCode.CONFLICT, message);
    }
}