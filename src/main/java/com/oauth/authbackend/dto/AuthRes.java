package com.oauth.authbackend.dto;

import com.oauth.authbackend.enums.UserStatus;

public record AuthRes(String token, UserStatus status) {
}
