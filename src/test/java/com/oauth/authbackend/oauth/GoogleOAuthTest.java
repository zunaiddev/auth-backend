package com.oauth.authbackend.oauth;

import com.oauth.authbackend.authentication.GoogleOAuth;
import com.oauth.authbackend.dto.OAuthUser;
import com.oauth.authbackend.utility.DotEnv;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;

class GoogleOAuthTest {
    private final GoogleOAuth oAuth;

    public GoogleOAuthTest() {
        final DotEnv dotEnv = new DotEnv();

        oAuth = new GoogleOAuth(new RestTemplate(),
                dotEnv.get("GOOGLE_CLIENT_ID"),
                dotEnv.get("GOOGLE_CLIENT_SECRET"),
                dotEnv.get("GOOGLE_REDIRECT_URI"));
    }

    @Test
    void getOAuthUser() {
        String code = "4/0ATX87lN5lJ7S8QJlgCQ6Fc3cQRUBmxf5Eba80ZZPL1O05kkQvJPT4i2_tscJ5nBNtwI0yQ";
        OAuthUser oAuthUser = oAuth.getOAuthUser(code);
        System.out.println(oAuthUser);
    }
}