package com.communityhelp.feature.service.impl;

import com.communityhelp.feature.dto.DashboardResponse;
import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.dbFeature.repository.EmergencyRepository;
import com.communityhelp.dbFeature.repository.UserRepository;
import com.communityhelp.feature.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final EmergencyRepository emergencyRepository;

    private final UserRepository userRepository;

    /**
     * Dashboard Statistics
     */
    @Override
    public DashboardResponse dashboard() {

        long totalRequests =
                emergencyRepository.count();

        long totalUsers =
                userRepository.count();

        long totalVolunteers =
                userRepository
                        .findByRole("VOLUNTEER")
                        .size();

        long pendingRequests =
                emergencyRepository
                        .findByStatus("PENDING")
                        .size();

        long completedRequests =
                emergencyRepository
                        .findByStatus("COMPLETED")
                        .size();

        return DashboardResponse.builder()
                .totalRequests(totalRequests)
                .totalUsers(totalUsers)
                .totalVolunteers(totalVolunteers)
                .pendingRequests(pendingRequests)
                .completedRequests(completedRequests)
                .build();
    }

    /**
     * Get All Emergency Requests
     */
    @Override
    public List<EmergencyRequest> getAllRequests() {

        return emergencyRepository.findAll();
    }

    /**
     * Get Request By ID
     */
    @Override
    public EmergencyRequest getRequestById(UUID id) {

        return emergencyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emergency request not found"));
    }

    /**
     * Delete Request
     */
    @Override
    public void deleteRequest(UUID id) {

        emergencyRepository.deleteById(id);
    }

    /**
     * Get All Users
     */
    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    /**
     * Get Volunteers
     */
    @Override
    public List<User> getVolunteers() {

        return userRepository.findByRole("VOLUNTEER");
    }

    /**
     * Block User
     */
    @Override
    public void blockUser(UUID id) {

        User user = userRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(false);
        userRepository.save(user);
    }

    /**
     * Activate User
     */
    @Override
    public void activateUser(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(true);

        userRepository.save(user);
    }

    /**
     * Statistics
     */
    @Override
    public Map<String, Object> statistics() {

        Map<String, Object> map =
                new HashMap<>();

        map.put("totalUsers", userRepository.count());

        map.put("totalRequests", emergencyRepository.count());

        map.put("pendingRequests", emergencyRepository.findByStatus("PENDING").size());

        map.put("completedRequests", emergencyRepository.findByStatus("COMPLETED").size());

        map.put("volunteers", userRepository.findByRole("VOLUNTEER").size());

        return map;
    }
}