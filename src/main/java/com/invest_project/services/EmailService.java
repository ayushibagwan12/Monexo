package com.invest_project.services;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
@Service
public class EmailService{

    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    private OtpService otpService;



    public void sendEmail(String to, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject("your otp code");
        message.setText("your OTP is:" + otp + "/notp will expire in 5 min");
        mailSender.send(message);
    }




}


