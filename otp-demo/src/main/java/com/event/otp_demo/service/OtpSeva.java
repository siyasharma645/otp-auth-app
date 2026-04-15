package com.event.otp_demo.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpSeva {

    private final Map<String, String> dabba = new ConcurrentHashMap<>();
    private final Random jhatka = new Random();
    private final JavaMailSender mailSender;

    public OtpSeva(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void bhejoOtp(String email) {
        String saf = email.trim().toLowerCase();
        String otp = String.format("%06d", jhatka.nextInt(1000000));

        dabba.put(saf, otp);

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(saf);
        msg.setSubject("Your OTP Code");
        msg.setText(
                "Hello,\n\n" +
                        "Your OTP is: " + otp + "\n\n" +
                        "Please do not share it with anyone.\n\n" +
                        "Regards,\nOTP Demo App"
        );

        mailSender.send(msg);
        System.out.println("OTP sent to " + saf + " -> " + otp);
    }

    public boolean checkOtp(String email, String otp) {
        String saf = email.trim().toLowerCase();
        String asli = dabba.get(saf);

        if (asli == null) {
            return false;
        }

        if (asli.equals(otp)) {
            dabba.remove(saf);
            return true;
        }

        return false;
    }
}