package com.oauth.authbackend.exception;

import com.oauth.authbackend.enums.ErrorCode;
import lombok.Getter;

@Getter
public class CodedException extends RuntimeException {
    private final ErrorCode code;

    public CodedException(String message) {
        this(null, message);
    }

    public CodedException(ErrorCode code, String message) {
        super(message);
        this.code = code;
    }
}