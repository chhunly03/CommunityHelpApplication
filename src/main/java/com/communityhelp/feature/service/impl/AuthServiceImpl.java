package com.communityhelp.feature.service.impl;

import com.communityhelp.config.jwt.JwtUtil;
import com.communityhelp.dbFeature.entity.OtpVerification;
import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.dbFeature.repository.OtpRepository;
import com.communityhelp.dbFeature.repository.UserRepository;
import com.communityhelp.feature.dto.AuthResponse;
import com.communityhelp.feature.dto.LoginRequest;
import com.communityhelp.feature.dto.RegisterRequest;
import com.communityhelp.feature.notification.service.EmailService;
import com.communityhelp.feature.service.AuthService;
import com.google.api.Authentication;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final OtpRepository otpRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    private final EmailService emailService;

    /**
     * Register
     */
    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByPhone(request.getPhone()).isPresent()) {
            throw new RuntimeException("Phone already registered");
        }

        User user = User.builder()
                .fullname(request.getFullname())
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .province(request.getProvince())
                .role("USER")
                .active(false)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        sendOtp(user);

        return AuthResponse.builder()
                .message("Register success. Please verify OTP.")
                .build();
    }

    /**
     * Login
     */
    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByPhone(request.getPhone())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                )
                        );

        if (!Boolean.TRUE.equals(user.getActive())) {

            throw new RuntimeException(
                    "Account not verified"
            );
        }

        boolean passwordMatch = passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatch) {

            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(
                        user.getPhone(),
                        user.getRole()
                );

        return AuthResponse.builder()
                .token(token)
                .role(user.getRole())
                .message("Login success")
                .build();
    }

    /**
     * Verify OTP
     */
    @Override
    public AuthResponse verifyOtp(String phone, String otp) {
        OtpVerification otpData = otpRepository.findTopByPhoneOrderByCreatedAtDesc(phone)
                        .orElseThrow(() -> new RuntimeException("OTP not found"));

        /**
         * OTP Expiration
         */
        if (otpData.getExpiredAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        /**
         * Max Attempt
         */
        if (otpData.getAttemptCount() >= 5) {
            throw new RuntimeException("Too many attempts");
        }

        /**
         * Invalid OTP
         */
        if (!otpData.getOtpCode().equals(otp)) {

            otpData.setAttemptCount(otpData.getAttemptCount() + 1);

            otpRepository.save(otpData);

            throw new RuntimeException("Invalid OTP");
        }

        otpData.setVerified(true);

        otpRepository.save(otpData);

        User user = userRepository
                        .findByPhone(phone)
                        .orElseThrow();

        user.setActive(true);

        userRepository.save(user);

        /**
         * Generate JWT
         */
        String token = jwtUtil.generateToken(
                        user.getPhone(),
                        user.getRole()
                );

        return AuthResponse.builder()
                .token(token)
                .role(user.getRole())
                .message("OTP verified successfully")
                .build();
    }

    /**
     * Resend OTP
     */
    @Override
    public void resendOtp(String phone) {
        User user = userRepository
                        .findByPhone(phone)
                        .orElseThrow(() ->
                                new RuntimeException("User not found"));
        sendOtp(user);
    }

    /**
     * Forgot Password
     */
    @Override
    public void forgotPassword(String phone) {

        User user = userRepository
                        .findByPhone(phone)
                        .orElseThrow(() ->
                                new RuntimeException("User not found"));
        sendOtp(user);
    }

    /**
     * Reset Password
     */
    @Override
    public void resetPassword(String phone, String otp, String newPassword) {

        verifyOtp(phone, otp);

        User user = userRepository.findByPhone(phone).orElseThrow();

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    /**
     * Current User
     */
    @Override
    public User getCurrentUser(String phone) {

        return userRepository
                .findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     * Send OTP
     */
    private void sendOtp(User user) {

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        OtpVerification otpVerification =
                OtpVerification.builder()
                        .phone(user.getPhone())
                        .otpCode(otp)
                        .expiredAt(LocalDateTime.now().plusMinutes(5))
                        .verified(false)
                        .attemptCount(0)
                        .createdAt(LocalDateTime.now())
                        .build();

        otpRepository.save(otpVerification);

        emailService.sendOtpEmail(
                user.getEmail(),
                otp
        );
    }
}