package com.communityhelp.dbFeature.repository;

import com.communityhelp.dbFeature.entity.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EmergencyRepository extends JpaRepository<EmergencyRequest, UUID> {

    List<EmergencyRequest> findByStatus(String status);

    List<EmergencyRequest> findByType(String type);
}