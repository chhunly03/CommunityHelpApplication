package com.communityhelp.feature.service.impl;

import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.dbFeature.repository.EmergencyRepository;
import com.communityhelp.feature.dto.EmergencyRequestDto;
import com.communityhelp.feature.service.EmergencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmergencyServiceImpl implements EmergencyService {

    private final EmergencyRepository emergencyRepository;

    private final SimpMessagingTemplate messagingTemplate;

    /**
     * Create Emergency Request
     */
    @Override
    public EmergencyRequest createRequest(EmergencyRequestDto dto) {

        EmergencyRequest request =
                EmergencyRequest.builder()

                        .type(dto.getType())

                        .description(dto.getDescription())

                        .latitude(dto.getLatitude())

                        .longitude(dto.getLongitude())

                        .emergencyLevel(dto.getEmergencyLevel())

                        .imageUrl(dto.getImageUrl())

                        .videoUrl(dto.getVideoUrl())

                        .status("PENDING")

                        .createdDate(LocalDateTime.now())

                        .build();

        EmergencyRequest saved = emergencyRepository.save(request);

        /**
         * Realtime WebSocket
         */
        messagingTemplate.convertAndSend("/topic/emergency", saved);

        return saved;
    }

    /**
     * Get All Requests
     */
    @Override
    public List<EmergencyRequest> getAllRequests() {

        return emergencyRepository.findAll();
    }

    /**
     * Get Request By ID
     */
    @Override
    public EmergencyRequest getById(UUID id) {

        return emergencyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emergency not found"));
    }

    /**
     * Update Status
     */
    @Override
    public EmergencyRequest updateStatus(UUID id, String status) {

        EmergencyRequest request = getById(id);

        request.setStatus(status);

        return emergencyRepository.save(request);
    }

    /**
     * Delete Request
     */
    @Override
    public void deleteRequest(UUID id) {
        emergencyRepository.deleteById(id);
    }

    /**
     * Upload File
     */
    @Override
    public String uploadFile(MultipartFile file) {

        try {

            /**
             * Validate Empty File
             */
            if (file.isEmpty()) {
                throw new RuntimeException("File is empty");
            }

            /**
             * Allowed Extensions
             */
            String originalName = file.getOriginalFilename();

            if (originalName == null) {
                throw new RuntimeException("Invalid file");
            }

            String extension = originalName.substring(originalName.lastIndexOf(".")).toLowerCase();

            List<String> allowed =
                    List.of(
                            ".jpg",
                            ".jpeg",
                            ".png",
                            ".mp4"
                    );

            if (!allowed.contains(extension)) {
                throw new RuntimeException("Unsupported file type");
            }

            /**
             * Create Upload Directory
             */
            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            /**
             * Generate Filename
             */
            String fileName = System.currentTimeMillis() + "_" + originalName;

            Path filePath = uploadPath.resolve(fileName);

            /**
             * Save File
             */
            Files.write(filePath, file.getBytes());

            return "/uploads/" + fileName;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * Volunteer Accept Request
     */
    @Override
    public EmergencyRequest acceptRequest(UUID id) {

        EmergencyRequest request = getById(id);
        request.setStatus("IN_PROGRESS");

        return emergencyRepository.save(request);
    }

    /**
     * Volunteer Complete Request
     */
    @Override
    public EmergencyRequest completeRequest(UUID id) {

        EmergencyRequest request = getById(id);

        request.setStatus("COMPLETED");

        return emergencyRepository.save(request);
    }

    /**
     * Pending Requests
     */
    @Override
    public List<EmergencyRequest> pendingRequests() {

        return emergencyRepository.findByStatus("PENDING");
    }

    /**
     * Completed Requests
     */
    @Override
    public List<EmergencyRequest> completedRequests() {

        return emergencyRepository.findByStatus("COMPLETED");
    }

    /**
     * Get By Type
     */
    @Override
    public List<EmergencyRequest> getByType(String type) {

        return emergencyRepository.findByType(type);
    }

    /**
     * Find Nearby Emergencies
     */
    @Override
    public List<EmergencyRequest> findNearby(Double lat, Double lng, Double radius) {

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
     * Statistics
     */
    @Override
    public Map<String, Object> statistics() {

        Map<String, Object> map = new HashMap<>();

        map.put("total", emergencyRepository.count());

        map.put("pending", emergencyRepository.findByStatus("PENDING").size());

        map.put("completed", emergencyRepository.findByStatus("COMPLETED").size());

        map.put("medical", emergencyRepository.findByType("MEDICAL").size());

        map.put("fire", emergencyRepository.findByType("FIRE").size());

        return map;
    }

    /**
     * Search Emergencies
     */
    @Override
    public List<EmergencyRequest> search(String keyword) {

        return emergencyRepository.findAll()

                .stream()

                .filter(item ->

                        item.getDescription()
                                .toLowerCase()
                                .contains(
                                        keyword.toLowerCase()
                                )
                )

                .collect(Collectors.toList());
    }

    /**
     * Distance Calculator
     * Haversine Formula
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