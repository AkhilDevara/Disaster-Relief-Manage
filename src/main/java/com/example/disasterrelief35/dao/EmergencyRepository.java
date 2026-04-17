package com.example.disasterrelief35.dao;

import com.example.disasterrelief35.entity.EmergencyReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmergencyRepository extends JpaRepository<EmergencyReport, Integer> {
}