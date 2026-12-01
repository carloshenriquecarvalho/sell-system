package com.carlos.web.config;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Encrypting {
    private Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

    public String encrypt(String password){
        String hash = argon2.hash(3, 365536, 1, password);
        return hash;
    }

    public Boolean verify(String password, String hash){
        return argon2.verify(hash, password);
    }
}
