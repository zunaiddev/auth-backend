package com.oauth.authbackend.service.impl;

import com.oauth.authbackend.authentication.GoogleOAuth;
import com.oauth.authbackend.dto.*;
import com.oauth.authbackend.enums.AuthProvider;
import com.oauth.authbackend.enums.Purpose;
import com.oauth.authbackend.enums.UserStatus;
import com.oauth.authbackend.exception.*;
import com.oauth.authbackend.model.Otp;
import com.oauth.authbackend.model.User;
import com.oauth.authbackend.service.AuthService;
import com.oauth.authbackend.service.OtpService;
import com.oauth.authbackend.service.UserService;
import com.oauth.authbackend.utility.LocalCache;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final GoogleOAuth googleOAuth;
    private final UserService userService;
    private final OtpService otpService;
    private final LocalCache localCache;

    @Override
    public AuthRes googleAuth(String code) {
        OAuthUser oAuthUser = googleOAuth.getOAuthUser(code);

        User user = userService.findByEmail(oAuthUser.email());

        if (user == null) {
            user = userService.save(new User(oAuthUser.name(), oAuthUser.email(), null, AuthProvider.GOOGLE));
        }

        final String token = "jwtToken";

        return new AuthRes(token, user.getStatus());
    }

    @Override
    public SignupRes signup(SignupReq req) {
        if (userService.existsByEmail(req.email())) {
            throw new ConflictException("user with email " + req.email() + " already exists");
        }

        User user = userService.create(req.name(), req.email(), req.password());

        Otp otp = otpService.generate(user, Purpose.VERIFICATION);

        System.out.println("Otp Generated: " + otp.getOtp());

        return new SignupRes(user.getId(), user.getName(), user.getEmail());
    }

    @Override
    public AuthRes login(LoginReq req) {
        User user = userService.findByEmail(req.email(), true);

        if (!user.getPassword().equals(req.password())) {
            throw new UnauthorizedException("Invalid Password");
        }

        if (user.getStatus().equals(UserStatus.INACTIVE) || !user.isEnabled()) {
            throw new InactiveException("user is inactive");
        }

        if (user.isLocked()) {
            throw new LockedException("user is locked");
        }

        if (user.getStatus().equals(UserStatus.UNVERIFIED)) {
            // send an otp again
        }

        if (user.getStatus().equals(UserStatus.MARK_AS_DELETED)) {
            // generate a new authentication token
        }

        return new AuthRes("jwtToken", user.getStatus());
    }

    @Override
    public ResendOtpRes resendOtp(String email) {
        User user = userService.findByEmail(email);

        if (user == null) {
            throw new UserNotFound("User not found with email: " + email);
        }

        if (user.getStatus().equals(UserStatus.ACTIVE)) {
            throw new UserAlreadyVerified("User Already verified");
        }

        OtpSentRecord lastOtp = (OtpSentRecord) localCache.get(email);

        if (lastOtp != null && lastOtp.allowedAt().isAfter(LocalDateTime.now())) {
            throw new TooEarlyException();
        }

        localCache.put(email, new OtpSentRecord(1, LocalDateTime.now().plusMinutes(5)));

        otpService.generate(user, Purpose.VERIFICATION);
        return new ResendOtpRes(email);
    }
}
