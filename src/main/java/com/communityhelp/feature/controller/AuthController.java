package com.communityhelp.feature.controller;

import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.feature.dto.AuthResponse;
import com.communityhelp.feature.dto.LoginRequest;
import com.communityhelp.feature.dto.RegisterRequest;
import com.communityhelp.feature.service.AuthService;
import org.springframework.security.core.Authentication;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Register
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {

        return ResponseEntity.ok(authService.register(request));
    }

    /**
     * Login
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    /**
     * Verify OTP
     */
    @PostMapping("/verify-otp")
    public ResponseEntity<AuthResponse> verifyOtp(@RequestParam String phone, @RequestParam String otp) {
        return ResponseEntity.ok(authService.verifyOtp(phone, otp));
    }

    /**
     * Resend OTP
     */
    @PostMapping("/resend-otp")
    public ResponseEntity<String> resendOtp(@RequestParam String phone) {

        authService.resendOtp(phone);

        return ResponseEntity.ok("OTP resent successfully");
    }

    /**
     * Forgot Password
     */
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String phone) {

        authService.forgotPassword(phone);

        return ResponseEntity.ok("Reset OTP sent");
    }

    /**
     * Reset Password
     */
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestParam String phone, @RequestParam String otp, @RequestParam String newPassword) {

        authService.resetPassword(phone, otp, newPassword);

        return ResponseEntity.ok("Password reset success");
    }

    /**
     * Current User
     */
    @GetMapping("/me")
    public ResponseEntity<User> me(Authentication authentication) {

        if (authentication == null) {
            throw new RuntimeException("Unauthorized");
        }

        return ResponseEntity.ok(authService.getCurrentUser(authentication.getName()));
    }
}