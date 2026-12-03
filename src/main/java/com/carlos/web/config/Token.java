package com.carlos.web.config;

import org.springframework.context.annotation.Configuration;

import java.security.SecureRandom;
import java.util.Base64;

@Configuration
public class Token {
    private final SecureRandom secureRandom = new SecureRandom();
    private final Base64.Encoder base64Encoder = Base64.getUrlEncoder();

    public String generateToken(String email){
        byte[] bytes = email.getBytes();
        secureRandom.nextBytes(bytes);
        return base64Encoder.encodeToString(bytes);
    }
}
