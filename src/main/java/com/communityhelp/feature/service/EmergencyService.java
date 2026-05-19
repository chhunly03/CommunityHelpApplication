package com.communityhelp.feature.service;

import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.feature.dto.EmergencyRequestDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface EmergencyService {

    EmergencyRequest createRequest(EmergencyRequestDto dto);

    List<EmergencyRequest> getAllRequests();

    EmergencyRequest getById(UUID id);

    EmergencyRequest updateStatus(UUID id, String status);

    void deleteRequest(UUID id);

    String uploadFile(MultipartFile file);

    EmergencyRequest acceptRequest(UUID id);

    EmergencyRequest completeRequest(UUID id);

    List<EmergencyRequest> pendingRequests();

    List<EmergencyRequest> completedRequests();

    List<EmergencyRequest> getByType(String type);

    List<EmergencyRequest> findNearby(Double lat, Double lng, Double radius);

    Map<String, Object> statistics();

    List<EmergencyRequest> search(String keyword);
}