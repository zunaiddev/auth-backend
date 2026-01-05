package com.oauth.authbackend.controller;

import com.oauth.authbackend.dto.*;
import com.oauth.authbackend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/google")
    public AuthRes googleAuth(@RequestParam String code) {
        return authService.googleAuth(code);
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public SignupRes signup(@Valid @RequestBody SignupReq req) {
        return authService.signup(req);
    }

    @PostMapping("/login")
    public AuthRes login(@Valid @RequestBody LoginReq req) {
        return authService.login(req);
    }

    @PostMapping("/resendotp")
    public ResendOtpRes resendOtp(@RequestParam String email) {
        return null;
    }

}
