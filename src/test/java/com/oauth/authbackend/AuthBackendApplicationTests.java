package com.oauth.authbackend;

import org.junit.jupiter.api.Test;

import java.util.Random;

class AuthBackendApplicationTests {

    @Test
    void contextLoads() {
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            int num = random.nextInt(10_00_00, 999999);

            System.out.println(num);
        }
    }

}
