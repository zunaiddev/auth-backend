package com.oauth.authbackend.service.impl;

import com.oauth.authbackend.authentication.GoogleOAuth;
import com.oauth.authbackend.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class UserServiceImplTest {
    @Autowired
    private UserServiceImpl userService;
    @MockitoBean
    private GoogleOAuth googleOAuth;

    @Test
    void create() {
        User user = userService.create("name", "email", "password");
        User user2 = userService.create("name", "email", "password");

        System.out.println(user);
    }
}