package com.invest_project.services;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpService {


    private final Map<String, OtpInfo> otpStorage = new HashMap<>();
    private final Random random = new Random();


    public String generateOtp(String email) {
        String otp = String.format("%06d", random.nextInt(999999)); // always 6 digits
        otpStorage.put(email, new OtpInfo(otp, LocalDateTime.now().plusMinutes(5)));
        return otp;
    }


    public boolean validateOtp(String email, String otp) {
        OtpInfo otpInfo = otpStorage.get(email);
        if (otpInfo == null) return false; // no OTP for this email
        if (LocalDateTime.now().isAfter(otpInfo.expiry)) return false; // expired
        return otpInfo.code.equals(otp); // must match
    }


    private static class OtpInfo {
        String code;
        LocalDateTime expiry;

        OtpInfo(String code, LocalDateTime expiry) {
            this.code = code;
            this.expiry = expiry;
        }
    }
}
