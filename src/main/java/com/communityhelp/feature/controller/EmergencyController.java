package com.communityhelp.feature.controller;

import com.communityhelp.feature.dto.EmergencyRequestDto;
import com.communityhelp.dbFeature.entity.EmergencyRequest;
import com.communityhelp.feature.service.EmergencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/help-request")
@RequiredArgsConstructor
public class EmergencyController {

    private final EmergencyService emergencyService;

    /**
     * Create Emergency Request
     */
    @PostMapping
    public ResponseEntity<EmergencyRequest> createRequest(

            @RequestBody EmergencyRequestDto dto

    ) {

        return ResponseEntity.ok(
                emergencyService.createRequest(dto)
        );
    }

    /**
     * Get All Emergency Requests
     */
    @GetMapping("/all")
    public ResponseEntity<List<EmergencyRequest>> getAllRequests() {

        return ResponseEntity.ok(
                emergencyService.getAllRequests()
        );
    }

    /**
     * Get Emergency By ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmergencyRequest> getById(

            @PathVariable UUID id

    ) {

        return ResponseEntity.ok(
                emergencyService.getById(id)
        );
    }

    /**
     * Update Emergency Status
     */
    @PutMapping("/status/{id}")
    public ResponseEntity<EmergencyRequest> updateStatus(

            @PathVariable UUID id,

            @RequestParam String status

    ) {

        return ResponseEntity.ok(
                emergencyService.updateStatus(
                        id,
                        status
                )
        );
    }

    /**
     * Delete Emergency Request
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRequest(

            @PathVariable UUID id

    ) {

        emergencyService.deleteRequest(id);

        return ResponseEntity.ok(
                "Emergency Request Deleted"
        );
    }

    /**
     * Upload Emergency File
     */
    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> uploadFile(

            @RequestParam("file")
            MultipartFile file

    ) {

        return ResponseEntity.ok(
                emergencyService.uploadFile(file)
        );
    }

    /**
     * Volunteer Accept Emergency
     */
    @PostMapping("/accept/{id}")
    public ResponseEntity<EmergencyRequest> acceptRequest(

            @PathVariable UUID id

    ) {

        return ResponseEntity.ok(
                emergencyService.acceptRequest(id)
        );
    }

    /**
     * Volunteer Complete Emergency
     */
    @PostMapping("/complete/{id}")
    public ResponseEntity<EmergencyRequest> completeRequest(

            @PathVariable UUID id

    ) {

        return ResponseEntity.ok(
                emergencyService.completeRequest(id)
        );
    }

    /**
     * Get Pending Emergencies
     */
    @GetMapping("/pending")
    public ResponseEntity<List<EmergencyRequest>> pendingRequests() {

        return ResponseEntity.ok(
                emergencyService.pendingRequests()
        );
    }

    /**
     * Get Completed Emergencies
     */
    @GetMapping("/completed")
    public ResponseEntity<List<EmergencyRequest>> completedRequests() {

        return ResponseEntity.ok(
                emergencyService.completedRequests()
        );
    }

    /**
     * Get Emergency By Type
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<EmergencyRequest>> getByType(

            @PathVariable String type

    ) {

        return ResponseEntity.ok(
                emergencyService.getByType(type)
        );
    }

    /**
     * Nearby Emergency Requests
     */
    @GetMapping("/nearby")
    public ResponseEntity<List<EmergencyRequest>> nearbyRequests(

            @RequestParam Double lat,

            @RequestParam Double lng,

            @RequestParam(defaultValue = "5")
            Double radius

    ) {

        return ResponseEntity.ok(
                emergencyService.findNearby(
                        lat,
                        lng,
                        radius
                )
        );
    }

    /**
     * Emergency Statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<Object> statistics() {

        return ResponseEntity.ok(
                emergencyService.statistics()
        );
    }

    /**
     * Search Emergencies
     */
    @GetMapping("/search")
    public ResponseEntity<List<EmergencyRequest>> search(

            @RequestParam String keyword

    ) {

        return ResponseEntity.ok(
                emergencyService.search(keyword)
        );
    }
}