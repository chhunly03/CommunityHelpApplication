package com.communityhelp.feature.controller;

import com.communityhelp.feature.dto.DashboardResponse;
import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.feature.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    /**
     * Dashboard Statistics
     */
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponse> dashboard() {

        DashboardResponse response = adminService.dashboard();

        return ResponseEntity.ok(response);
    }

    /**
     * Get All Emergency Requests
     */
    @GetMapping("/requests")
    public ResponseEntity<List<EmergencyRequest>> getAllRequests() {

        List<EmergencyRequest> response = adminService.getAllRequests();

        return ResponseEntity.ok(response);
    }

    /**
     * Get Emergency Request By ID
     */
    @GetMapping("/requests/{id}")
    public ResponseEntity<EmergencyRequest> getRequestById(@PathVariable UUID id) {

        EmergencyRequest response = adminService.getRequestById(id);

        return ResponseEntity.ok(response);
    }

    /**
     * Delete Emergency Request
     */
    @DeleteMapping("/requests/{id}")
    public ResponseEntity<String> deleteRequest(@PathVariable UUID id) {

        adminService.deleteRequest(id);

        return ResponseEntity.ok("Emergency Request Deleted");
    }

    /**
     * Get All Users
     */
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {

        List<User> response = adminService.getAllUsers();

        return ResponseEntity.ok(response);
    }

    /**
     * Get All Volunteers
     */
    @GetMapping("/volunteers")
    public ResponseEntity<List<User>> getVolunteers() {

        List<User> response = adminService.getVolunteers();

        return ResponseEntity.ok(response);
    }

    /**
     * Block User
     */
    @PutMapping("/block-user/{id}")
    public ResponseEntity<String> blockUser(@PathVariable UUID id) {

        adminService.blockUser(id);

        return ResponseEntity.ok("User blocked successfully");
    }

    /**
     * Activate User
     */
    @PutMapping("/activate-user/{id}")
    public ResponseEntity<String> activateUser(@PathVariable UUID id) {

        adminService.activateUser(id);

        return ResponseEntity.ok("User activated successfully");
    }

    /**
     * Emergency Statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> statistics() {

        Map<String, Object> response = adminService.statistics();

        return ResponseEntity.ok(response);
    }
}