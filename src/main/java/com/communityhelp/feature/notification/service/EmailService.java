package com.communityhelp.feature.notification.service;

public interface EmailService {
    void sendOtpEmail(String toEmail, String otp);
}