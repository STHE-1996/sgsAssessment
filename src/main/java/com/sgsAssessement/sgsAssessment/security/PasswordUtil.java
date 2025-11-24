package com.sgsAssessement.sgsAssessment.security;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public class PasswordUtil {

    public String encode(String rawPassword) {
        String encodedString = URLEncoder.encode(rawPassword, StandardCharsets.UTF_8);
        return BCrypt.hashpw(encodedString, BCrypt.gensalt(4));
    }

    public boolean matches(String rawPassword, String encodedPassword) {
        String encodedString = URLEncoder.encode(rawPassword, StandardCharsets.UTF_8);
        return BCrypt.checkpw(encodedString, encodedPassword);
    }
}
