package com.disasterrelief.disasterrelief.repository;

import com.disasterrelief.disasterrelief.entity.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CitizenRepository extends JpaRepository<Citizen, Long> {

    // The underscore is mandatory for nested properties
    Optional<Citizen> findByUser_UserId(Long userId);
}