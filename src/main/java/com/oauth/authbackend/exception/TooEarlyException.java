package com.oauth.authbackend.exception;

public class TooEarlyException extends RuntimeException {
    public TooEarlyException() {
        super("Try again after some time");
    }
}