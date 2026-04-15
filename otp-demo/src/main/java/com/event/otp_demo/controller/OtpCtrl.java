package com.event.otp_demo.controller;

import com.event.otp_demo.dto.ApiRes;
import com.event.otp_demo.dto.OtpSendReq;
import com.event.otp_demo.dto.OtpVerifyReq;
import com.event.otp_demo.service.AuthSeva;
import com.event.otp_demo.service.OtpSeva;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/otp")
@CrossOrigin(origins = "*")
public class OtpCtrl {

    private final OtpSeva seva;
    private final AuthSeva authSeva;

    public OtpCtrl(OtpSeva seva, AuthSeva authSeva) {
        this.seva = seva;
        this.authSeva = authSeva;
    }

    @PostMapping("/send")
    public ResponseEntity<ApiRes> sendOtp(@Valid @RequestBody OtpSendReq req) {
        try {
            seva.bhejoOtp(req.getEmail());
            return ResponseEntity.ok(new ApiRes(true, "OTP sent successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiRes(false, "Failed to send OTP"));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<ApiRes> verifyOtp(@Valid @RequestBody OtpVerifyReq req) {
        boolean sahi = seva.checkOtp(req.getEmail(), req.getOtp());

        if (sahi) {
            authSeva.markVerified(req.getEmail());
            return ResponseEntity.ok(new ApiRes(true, "OTP verified successfully"));
        }

        return ResponseEntity.badRequest().body(new ApiRes(false, "Invalid OTP"));
    }
}