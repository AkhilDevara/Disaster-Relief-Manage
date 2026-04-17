package com.example.disasterrelief35.dao;

import com.example.disasterrelief35.entity.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CitizenRepository extends JpaRepository<Citizen, Integer> {
    // Find citizens by their verification status (Pending, Verified, etc.)
    List<Citizen> findByStatus(String status);
}