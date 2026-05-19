package com.communityhelp.feature.service.impl;

import com.communityhelp.config.jwt.JwtUtil;
import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.dbFeature.entity.VolunteerLocation;
import com.communityhelp.dbFeature.repository.EmergencyRepository;
import com.communityhelp.dbFeature.repository.UserRepository;
import com.communityhelp.dbFeature.repository.VolunteerLocationRepository;
import com.communityhelp.feature.dto.VolunteerLocationDto;
import com.communityhelp.feature.service.VolunteerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VolunteerServiceImpl implements VolunteerService {

    private final VolunteerLocationRepository volunteerLocationRepository;

    private final EmergencyRepository emergencyRepository;

    private final UserRepository userRepository;

    private final JwtUtil jwtUtil;

    /**
     * Update Volunteer Location
     */
    @Override
    public VolunteerLocation updateLocation(VolunteerLocationDto dto, String authorization) {

        User volunteer =
                getUserFromToken(authorization);

        VolunteerLocation location = volunteerLocationRepository.findByVolunteer(volunteer)
                        .orElse(VolunteerLocation.builder().volunteer(volunteer).build());

        location.setLatitude(dto.getLatitude());

        location.setLongitude(dto.getLongitude());

        location.setLastUpdate(LocalDateTime.now());

        return volunteerLocationRepository.save(location);
    }

    /**
     * Get Volunteer Location
     */
    @Override
    public VolunteerLocation getLocation(String authorization) {

        User volunteer = getUserFromToken(authorization);

        return volunteerLocationRepository.findByVolunteer(volunteer)
                .orElseThrow(() -> new RuntimeException("Location not found"));
    }

    /**
     * Accept Emergency Request
     */
    @Override
    public EmergencyRequest acceptRequest(

            UUID requestId,
            String authorization

    ) {

        User volunteer = getUserFromToken(authorization);

        EmergencyRequest request = emergencyRepository
                        .findById(requestId)
                        .orElseThrow(() -> new RuntimeException("Emergency not found"));

        request.setStatus("IN_PROGRESS");

        return emergencyRepository.save(request);
    }

    /**
     * Complete Emergency Request
     */
    @Override
    public EmergencyRequest completeRequest(UUID requestId, String authorization) {

        User volunteer = getUserFromToken(authorization);

        EmergencyRequest request =
                emergencyRepository
                        .findById(requestId)
                        .orElseThrow(() -> new RuntimeException("Emergency not found"));

        request.setStatus("COMPLETED");

        return emergencyRepository.save(request);
    }

    /**
     * Nearby Emergency Requests
     */
    @Override
    public List<EmergencyRequest> nearbyRequests(Double lat, Double lng, Double radius) {

        List<EmergencyRequest> all = emergencyRepository.findAll();

        return all.stream()
                .filter(item -> {

                    double distance =
                            calculateDistance(
                                    lat,
                                    lng,
                                    item.getLatitude(),
                                    item.getLongitude()
                            );

                    return distance <= radius;
                })
                .collect(Collectors.toList());
    }

    /**
     * Dashboard Statistics
     */
    @Override
    public Map<String, Object> dashboard(String authorization) {

        User volunteer = getUserFromToken(authorization);

        Map<String, Object> map = new HashMap<>();

        map.put("activeRequests", emergencyRepository.findByStatus("IN_PROGRESS").size());

        map.put("completedRequests", emergencyRepository.findByStatus("COMPLETED").size());

        map.put("volunteer", volunteer.getFullname());

        return map;
    }

    /**
     * Volunteer Profile
     */
    @Override
    public User profile(String authorization) {
        return getUserFromToken(authorization);
    }

    /**
     * Active Requests
     */
    @Override
    public List<EmergencyRequest> activeRequests(String authorization) {

        return emergencyRepository.findByStatus("IN_PROGRESS");
    }

    /**
     * Completed Requests
     */
    @Override
    public List<EmergencyRequest> completedRequests(String authorization) {
        return emergencyRepository.findByStatus("COMPLETED");
    }

    /**
     * Rate Volunteer
     */
    @Override
    public void rateVolunteer(UUID requestId, Integer rating, String comment) {
        System.out.println("Volunteer Rated: " + rating);
    }

    /**
     * Get All Volunteers
     */
    @Override
    public List<User> allVolunteers() {

        return userRepository.findByRole("VOLUNTEER");
    }

    /**
     * Update Availability
     */
    @Override
    public void updateAvailability(String authorization, Boolean available) {

        User volunteer = getUserFromToken(authorization);

        volunteer.setActive(available);

        userRepository.save(volunteer);
    }

    /**
     * Extract User From JWT
     */
    private User getUserFromToken(String authorization) {

        String token = authorization.replace("Bearer ", "");

        String phone = jwtUtil.extractUsername(token);

        return userRepository
                .findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     * Distance Calculator
     */
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {

        final int EARTH_RADIUS = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);

        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2)
                        * Math.sin(latDistance / 2)

                        + Math.cos(Math.toRadians(lat1))
                        * Math.cos(Math.toRadians(lat2))

                        * Math.sin(lonDistance / 2)
                        * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(
                        Math.sqrt(a),
                        Math.sqrt(1 - a)
                );

        return EARTH_RADIUS * c;
    }
}