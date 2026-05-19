package com.communityhelp.feature.service;

import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.feature.dto.AuthResponse;
import com.communityhelp.feature.dto.LoginRequest;
import com.communityhelp.feature.dto.RegisterRequest;
import com.google.api.Authentication;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse verifyOtp(String phone, String otp);

    void resendOtp(String phone);

    void forgotPassword(String phone);

    void resetPassword(String phone, String otp, String newPassword);

    User getCurrentUser(String phone);
}