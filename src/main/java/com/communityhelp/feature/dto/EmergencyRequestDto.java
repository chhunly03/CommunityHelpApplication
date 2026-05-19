package com.communityhelp.feature.dto;

import lombok.Data;

@Data
public class EmergencyRequestDto {

    private String type;

    private String description;

    private Double latitude;

    private Double longitude;

    private String emergencyLevel;

    private String imageUrl;

    private String videoUrl;
}