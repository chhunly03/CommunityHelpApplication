package com.communityhelp.feature.notification.service.impl;


import com.communityhelp.feature.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendOtpEmail(String toEmail, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject("Community Help OTP Verification");

        message.setText("Your OTP Code is: "
                        + otp
                        + "\n\n"
                        + "Valid for 5 minutes."

        );

        mailSender.send(message);
    }
}