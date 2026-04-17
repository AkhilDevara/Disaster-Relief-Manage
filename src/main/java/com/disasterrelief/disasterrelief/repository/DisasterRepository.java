package com.disasterrelief.disasterrelief.repository;

import com.disasterrelief.disasterrelief.entity.Disaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DisasterRepository extends JpaRepository<Disaster, Long> {
    // Can be used to find disasters by location or type later
}