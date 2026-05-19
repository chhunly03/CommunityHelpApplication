package com.communityhelp.dbFeature.repository;

import com.communityhelp.dbFeature.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OtpRepository extends JpaRepository<OtpVerification, UUID> {

    Optional<OtpVerification> findTopByPhoneOrderByCreatedAtDesc(String phone);
}