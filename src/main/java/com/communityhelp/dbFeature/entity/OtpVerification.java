package com.communityhelp.dbFeature.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "otp_verification")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpVerification {

    @Id
    @GeneratedValue
    private UUID id;

    private String phone;

    private String otpCode;

    private LocalDateTime expiredAt;

    private Boolean verified;

    private Integer attemptCount;

    private LocalDateTime createdAt;
}