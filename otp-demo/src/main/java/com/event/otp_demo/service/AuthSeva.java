package com.event.otp_demo.service;

import com.event.otp_demo.config.JwtUtil;
import com.event.otp_demo.dto.LoginReq;
import com.event.otp_demo.dto.SignupReq;
import com.event.otp_demo.model.UserData;
import com.event.otp_demo.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthSeva {

    private final UserRepo repo;
    private final OtpSeva otpSeva;
    private final JwtUtil jwtUtil;

    public AuthSeva(UserRepo repo, OtpSeva otpSeva, JwtUtil jwtUtil) {
        this.repo = repo;
        this.otpSeva = otpSeva;
        this.jwtUtil = jwtUtil;
    }

    public String signup(SignupReq req) {
        String email = req.getEmail().trim().toLowerCase();

        if (repo.findByEmail(email).isPresent()) {
            return "User already exists";
        }

        UserData user = new UserData(
                req.getName().trim(),
                email,
                req.getPassword(),
                false
        );

        repo.save(user);
        otpSeva.bhejoOtp(email);

        return "Signup successful. OTP sent to email.";
    }

    public String login(LoginReq req) {
        String email = req.getEmail().trim().toLowerCase();

        Optional<UserData> opt = repo.findByEmail(email);

        if (opt.isEmpty()) {
            return null;
        }

        UserData user = opt.get();

        if (!user.isVerified()) {
            return "NOT_VERIFIED";
        }

        if (!user.getPassword().equals(req.getPassword())) {
            return "WRONG_PASSWORD";
        }

        return jwtUtil.genToken(email);
    }

    public void markVerified(String email) {
        String saf = email.trim().toLowerCase();

        repo.findByEmail(saf).ifPresent(user -> {
            user.setVerified(true);
            repo.save(user);
        });
    }
}