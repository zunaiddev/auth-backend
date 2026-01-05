package com.oauth.authbackend.service.impl;

import com.oauth.authbackend.dto.AuthRes;
import com.oauth.authbackend.dto.SignupReq;
import com.oauth.authbackend.dto.SignupRes;
import com.oauth.authbackend.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AuthServiceImplTest {

    @Autowired
    private AuthService authService;

//    private GoogleOAuth googleOAuth;
//
//    @MockitoBean
//    private UserService userService;

    @Test
    void googleAuth() {
        String code = "4%2F0ATX87lN5R3oa2eIzzBQmpXEIxWnXdKPVTvrue95mgi99tx88hfFx4JBM6ZCIPDzKu5TwnQ";

//        when(googleOAuth.getOAuthUser(code))
//                .thenReturn(new OAuthUser("name", "email", "idToken"));

        AuthRes res = authService.googleAuth(code);

        System.out.println(res);
    }

    @Test
    void signup() {
        SignupReq req = new SignupReq("name", "email", "password");
        SignupRes res = authService.signup(req);

        System.out.println(res);
    }
}
