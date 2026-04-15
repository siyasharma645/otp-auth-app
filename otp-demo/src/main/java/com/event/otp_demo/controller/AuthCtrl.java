package com.event.otp_demo.controller;

import com.event.otp_demo.dto.ApiRes;
import com.event.otp_demo.dto.LoginReq;
import com.event.otp_demo.dto.SignupReq;
import com.event.otp_demo.service.AuthSeva;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:8080", allowCredentials = "true")
public class AuthCtrl {

    private final AuthSeva seva;

    public AuthCtrl(AuthSeva seva) {
        this.seva = seva;
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiRes> signup(@Valid @RequestBody SignupReq req) {
        String msg = seva.signup(req);

        if ("User already exists".equals(msg)) {
            return ResponseEntity.badRequest().body(new ApiRes(false, msg));
        }

        return ResponseEntity.ok(new ApiRes(true, msg));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiRes> login(@Valid @RequestBody LoginReq req) {
        String out = seva.login(req);

        if (out == null) {
            return ResponseEntity.badRequest().body(new ApiRes(false, "User not found"));
        }

        if ("NOT_VERIFIED".equals(out)) {
            return ResponseEntity.badRequest().body(new ApiRes(false, "Please verify your email first"));
        }

        if ("WRONG_PASSWORD".equals(out)) {
            return ResponseEntity.badRequest().body(new ApiRes(false, "Wrong password"));
        }

        ResponseCookie cookie = ResponseCookie.from("jwt", out)
                .httpOnly(true)
                .secure(false) // change to true on HTTPS
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofDays(1))
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new ApiRes(true, "Login successful"));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiRes> logout() {
        ResponseCookie cookie = ResponseCookie.from("jwt", "")
                .httpOnly(true)
                .secure(false) // change to true on HTTPS
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ZERO)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new ApiRes(true, "Logged out successfully"));
    }
}