package com.EjecicioHahing;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class SecureHashUtil {

    private static final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public static String hash(String password) {
        return encoder.encode(password);
    }

    public static boolean verificar(String password, String hash) {
        return encoder.matches(password, hash);
    }
}