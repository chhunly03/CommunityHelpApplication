package com.communityhelp.dbFeature.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "volunteer_location")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VolunteerLocation {

    @Id
    @GeneratedValue
    private UUID id;

    @OneToOne
    @JoinColumn(name = "volunteer_id")
    private User volunteer;

    private Double latitude;

    private Double longitude;

    private LocalDateTime lastUpdate;
}