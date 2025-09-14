package com.cjc.app.config;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component
public class PasswordGenerate {

	private static final String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String CHAR_UPPER = CHAR_LOWER.toUpperCase();
    private static final String NUMBER = "0123456789";
   // private static final String SPECIAL_CHAR = "!@#$%^&*()-_=+[{]}\\|;:'\",<.>/?";

    private static final String PASSWORD_CHARS = CHAR_LOWER + CHAR_UPPER + NUMBER ;//+ SPECIAL_CHAR;
    private static final int PASSWORD_LENGTH = 12; // You can adjust the length

    public String generateRandomPassword() {
        SecureRandom random = new SecureRandom(); // Use SecureRandom for better security
        StringBuilder password = new StringBuilder(PASSWORD_LENGTH);

        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            int randomIndex = random.nextInt(PASSWORD_CHARS.length());
            password.append(PASSWORD_CHARS.charAt(randomIndex));
        }
        return password.toString();
    }
}
