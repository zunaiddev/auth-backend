package com.oauth.authbackend.service.impl;

import com.oauth.authbackend.authentication.GoogleOAuth;
import com.oauth.authbackend.dto.AuthRes;
import com.oauth.authbackend.dto.OAuthUser;
import com.oauth.authbackend.service.AuthService;
import com.oauth.authbackend.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.when;

@SpringBootTest
class AuthServiceImplTest {

    @Autowired
    private AuthService authService;

    @MockitoBean
    private GoogleOAuth googleOAuth;

    @MockitoBean
    private UserService userService;

    @Test
    void googleAuth() {
        String code = "dummy-code";

        when(googleOAuth.getOAuthUser(code))
                .thenReturn(new OAuthUser("name", "email", "idToken"));

        AuthRes res = authService.googleAuth(code);

        System.out.println(res);
    }
}
