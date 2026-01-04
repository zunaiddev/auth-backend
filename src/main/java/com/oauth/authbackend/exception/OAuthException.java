package com.oauth.authbackend.exception;

public class OAuthException extends RuntimeException {
    public OAuthException(String message) {
        super(message);
    }
}
