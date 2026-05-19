package com.communityhelp.feature.service;

import com.communityhelp.feature.dto.DashboardResponse;
import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.dbFeature.entity.User;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface AdminService {

    DashboardResponse dashboard();

    List<EmergencyRequest> getAllRequests();

    EmergencyRequest getRequestById(UUID id);

    void deleteRequest(UUID id);

    List<User> getAllUsers();

    List<User> getVolunteers();

    void blockUser(UUID id);

    void activateUser(UUID id);

    Map<String, Object> statistics();
}