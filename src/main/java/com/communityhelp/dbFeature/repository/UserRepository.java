package com.communityhelp.dbFeature.repository;

import com.communityhelp.dbFeature.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByPhone(String phone);

    List<User> findByRole(String role);
}