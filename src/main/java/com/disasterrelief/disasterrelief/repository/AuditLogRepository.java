package com.disasterrelief.disasterrelief.repository;

import com.disasterrelief.disasterrelief.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    // Standard JPA methods like save() are inherited automatically
}