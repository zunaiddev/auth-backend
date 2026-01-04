package com.oauth.authbackend.authentication;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.oauth.authbackend.dto.OAuthUser;
import com.oauth.authbackend.exception.OAuthException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleOAuth {
    private final RestTemplate restTemplate;
    private final HttpHeaders headers;
    private final MultiValueMap<String, String> params;
    private final String URL;

    public GoogleOAuth(RestTemplate restTemplate, @Value("${GOOGLE_CLIENT_ID}") String clientId,
                       @Value("${GOOGLE_CLIENT_SECRET}") String clientSecret,
                       @Value("$GOOGLE_REDIRECT_URI") String redirectUri) {
        this.restTemplate = restTemplate;
        this.headers = new HttpHeaders();
        this.params = new LinkedMultiValueMap<>();
        this.URL = "https://oauth2.googleapis.com/token";

        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        params.add("code", "");
        params.add("client_id", clientId);
        params.add("client_secret", clientSecret);
        params.add("redirect_uri", redirectUri);
        params.add("grant_type", "authorization_code");
    }

    private OAuthRes getAccessToken(String code) {
        params.set("code", code);
        HttpEntity<MultiValueMap<String, String>> body = new HttpEntity<>(params, headers);

        try {
            ResponseEntity<OAuthRes> res = restTemplate.postForEntity(URL, body, OAuthRes.class);
            return res.getBody();
        } catch (Exception e) {
            throw new OAuthException(e.getMessage());
        }
    }

    public OAuthUser getOAuthUser(String code) {
        OAuthRes oAuthRes = this.getAccessToken(code);
        String url = "https://oauth2.googleapis.com/tokeninfo?id_token=" + oAuthRes.idToken();

        try {
            ResponseEntity<UserInfo> response = restTemplate.getForEntity(url, UserInfo.class);

            UserInfo userInfo = response.getBody();

            if (userInfo == null) throw new OAuthException("Invalid token");

            if (!userInfo.verified()) throw new OAuthException("Email not verified");

            if (userInfo.name() == null || userInfo.email() == null) throw new OAuthException("Null Email or Name");

            return new OAuthUser(userInfo.name(), userInfo.email(), userInfo.picture());
        } catch (Exception e) {
            throw new OAuthException(e.getMessage());
        }
    }

    private record OAuthRes(@JsonProperty("access_token") String accessToken,
                            @JsonProperty("id_token") String idToken,
                            @JsonProperty("refresh_token") String refreshToken,
                            @JsonProperty("token_type") String tokenType,
                            @JsonProperty("expires_in") Long expiresIn,
                            String scope) {
    }

    private record UserInfo(String name, String email, String picture,
                            @JsonProperty("email_verified") boolean verified) {
    }
}