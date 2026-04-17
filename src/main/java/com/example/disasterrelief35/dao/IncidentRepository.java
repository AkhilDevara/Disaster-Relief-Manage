package com.example.disasterrelief35.dao;

import com.example.disasterrelief35.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository extends JpaRepository<Incident, Integer> {
}