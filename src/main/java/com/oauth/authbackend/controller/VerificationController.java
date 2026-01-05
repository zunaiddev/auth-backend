package com.oauth.authbackend.controller;

import com.oauth.authbackend.service.VerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping("/verification")
@RequiredArgsConstructor
public class VerificationController {
    private final VerificationService verificationService;

    @RequestMapping("/email")
    public void verifyEmail(@RequestParam int otp) {
        verificationService.verifyEmail(otp);
    }
}