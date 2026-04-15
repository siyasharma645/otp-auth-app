package com.event.otp_demo.controller;

import com.event.otp_demo.config.JwtUtil;
import com.event.otp_demo.dto.ApiRes;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:8080", allowCredentials = "true")
public class UserCtrl {

    private final JwtUtil jwtUtil;

    public UserCtrl(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/profile")
    public ResponseEntity<?> profile(HttpServletRequest request) {
        String token = getJwtFromCookies(request);

        if (token == null || !jwtUtil.isValid(token)) {
            return ResponseEntity.status(401).body(new ApiRes(false, "Unauthorized"));
        }

        String email = jwtUtil.getEmailFromToken(token);
        return ResponseEntity.ok("Logged in as: " + email);
    }

    private String getJwtFromCookies(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        if (cookies == null) {
            return null;
        }

        for (Cookie c : cookies) {
            if ("jwt".equals(c.getName())) {
                return c.getValue();
            }
        }

        return null;
    }
}