package com.communityhelp.feature.service;



import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.dbFeature.entity.VolunteerLocation;
import com.communityhelp.feature.dto.VolunteerLocationDto;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface VolunteerService {

    VolunteerLocation updateLocation(VolunteerLocationDto dto, String authorization);

    VolunteerLocation getLocation(String authorization);

    EmergencyRequest acceptRequest(UUID requestId, String authorization);

    EmergencyRequest completeRequest(UUID requestId, String authorization);

    List<EmergencyRequest> nearbyRequests(Double lat, Double lng, Double radius);

    Map<String, Object> dashboard(String authorization);

    User profile(String authorization);

    List<EmergencyRequest> activeRequests(String authorization);

    List<EmergencyRequest> completedRequests(String authorization);

    void rateVolunteer(UUID requestId, Integer rating, String comment);

    List<User> allVolunteers();

    void updateAvailability(String authorization, Boolean available);
}