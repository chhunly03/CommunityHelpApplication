package com.communityhelp.dbFeature.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue
    private UUID id;

    private String fullname;

    @Column(unique = true)
    private String phone;

    private String email;

    private String password;

    private String role;

    private String province;

    private Boolean active;

    private LocalDateTime createdAt;
}