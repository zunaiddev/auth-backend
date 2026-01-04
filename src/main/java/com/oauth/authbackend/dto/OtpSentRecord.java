package com.oauth.authbackend.dto;

import java.time.LocalDateTime;

public record OtpSentRecord(int attempt, LocalDateTime allowedAt) {
}
