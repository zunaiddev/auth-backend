package com.oauth.authbackend.dto;

import com.oauth.authbackend.enums.ErrorCode;

public record ErrorRes(ErrorCode code, String message) {
    public ErrorRes(String message) {
        this(null, message);
    }
}
