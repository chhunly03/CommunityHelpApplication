package com.communityhelp.feature.controller;


import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.dbFeature.entity.VolunteerLocation;
import com.communityhelp.feature.dto.VolunteerLocationDto;
import com.communityhelp.feature.service.VolunteerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/volunteer")
@RequiredArgsConstructor
public class VolunteerController {

    private final VolunteerService volunteerService;

    /**
     * Update Volunteer Location
     */
    @PostMapping("/location")
    public ResponseEntity<VolunteerLocation> updateLocation(@RequestBody VolunteerLocationDto dto, @RequestHeader("Authorization") String authorization) {

        return ResponseEntity.ok(volunteerService.updateLocation(dto, authorization));
    }

    /**
     * Get Volunteer Current Location
     */
    @GetMapping("/location")
    public ResponseEntity<VolunteerLocation> getLocation(@RequestHeader("Authorization") String authorization) {
        return ResponseEntity.ok(volunteerService.getLocation(authorization));
    }

    /**
     * Accept Emergency Request
     */
    @PostMapping("/accept/{requestId}")
    public ResponseEntity<EmergencyRequest> acceptRequest(@PathVariable UUID requestId, @RequestHeader("Authorization") String authorization) {
        return ResponseEntity.ok(volunteerService.acceptRequest(requestId, authorization)
        );
    }

    /**
     * Complete Emergency Request
     */
    @PostMapping("/complete/{requestId}")
    public ResponseEntity<EmergencyRequest> completeRequest(@PathVariable UUID requestId, @RequestHeader("Authorization") String authorization) {

        return ResponseEntity.ok(
                volunteerService.completeRequest(
                        requestId,
                        authorization
                )
        );
    }

    /**
     * Get Nearby Emergency Requests
     */
    @GetMapping("/nearby-requests")
    public ResponseEntity<List<EmergencyRequest>> nearbyRequests(@RequestParam Double lat, @RequestParam Double lng, @RequestParam(defaultValue = "5") Double radius) {

        return ResponseEntity.ok(volunteerService.nearbyRequests(lat, lng, radius));
    }

    /**
     * Volunteer Dashboard Statistics
     */
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> dashboard(@RequestHeader("Authorization") String authorization) {

        return ResponseEntity.ok(
                volunteerService.dashboard(
                        authorization
                )
        );
    }

    /**
     * Get Volunteer Profile
     */
    @GetMapping("/profile")
    public ResponseEntity<User> profile(@RequestHeader("Authorization") String authorization) {

        return ResponseEntity.ok(
                volunteerService.profile(
                        authorization
                )
        );
    }

    /**
     * Volunteer Active Requests
     */
    @GetMapping("/active-requests")
    public ResponseEntity<List<EmergencyRequest>> activeRequests(@RequestHeader("Authorization") String authorization) {

        return ResponseEntity.ok(
                volunteerService.activeRequests(
                        authorization
                )
        );
    }

    /**
     * Volunteer Completed Requests
     */
    @GetMapping("/completed-requests")
    public ResponseEntity<List<EmergencyRequest>> completedRequests(@RequestHeader("Authorization") String authorization) {

        return ResponseEntity.ok(
                volunteerService.completedRequests(
                        authorization
                )
        );
    }

    /**
     * Volunteer Rating
     */
    @PostMapping("/rate/{requestId}")
    public ResponseEntity<String> rateVolunteer(@PathVariable UUID requestId, @RequestParam Integer rating, @RequestParam(required = false) String comment) {

        volunteerService.rateVolunteer(
                requestId,
                rating,
                comment
        );

        return ResponseEntity.ok("Volunteer rated successfully");
    }

    /**
     * Get All Volunteers
     */
    @GetMapping("/all")
    public ResponseEntity<List<User>> allVolunteers() {

        return ResponseEntity.ok(volunteerService.allVolunteers());
    }

    /**
     * Volunteer Availability
     */
    @PutMapping("/availability")
    public ResponseEntity<String> availability(@RequestHeader("Authorization") String authorization, @RequestParam Boolean available) {

        volunteerService.updateAvailability(authorization, available);

        return ResponseEntity.ok("Availability updated");
    }
}