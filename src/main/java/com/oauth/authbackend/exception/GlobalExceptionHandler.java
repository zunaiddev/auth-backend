package com.oauth.authbackend.exception;

import com.oauth.authbackend.dto.ErrorRes;
import com.oauth.authbackend.enums.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorRes handleException(Exception exp) {
        log.error("Internal Server Error {}", exp.getMessage());
        return new ErrorRes("Internal Server Error");
    }

    @ExceptionHandler(ConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorRes handleConflict(ConflictException exp) {
        log.error("Conflict Error {}", exp.getMessage());
        return new ErrorRes(ErrorCode.CONFLICT, exp.getMessage());
    }

    @ExceptionHandler(UserNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorRes handleNotFound(UserNotFound exp) {
        log.error("User Not Found {}", exp.getMessage());
        return new ErrorRes(ErrorCode.USER_NOT_FOUND, exp.getMessage());
    }

    
}
