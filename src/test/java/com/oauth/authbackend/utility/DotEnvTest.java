package com.oauth.authbackend.utility;

import org.junit.jupiter.api.Test;

class DotEnvTest {
    static DotEnv dotEnv = new DotEnv();


    @Test
    void loadEnv() {
        System.out.println(dotEnv.getAll());
    }
}