package com.communityhelp.dbFeature.repository;


import com.communityhelp.dbFeature.entity.User;
import com.communityhelp.dbFeature.entity.VolunteerLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface VolunteerLocationRepository extends JpaRepository<VolunteerLocation, UUID> {

    Optional<VolunteerLocation> findByVolunteer(User volunteer);
}