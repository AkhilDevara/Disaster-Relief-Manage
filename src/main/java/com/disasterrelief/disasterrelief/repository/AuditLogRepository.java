package com.disasterrelief.disasterrelief.repository;

import com.disasterrelief.disasterrelief.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for AuditLog entity.
 * JpaRepository provides all standard CRUD operations
 * (save, findById, findAll, delete) automatically.
 */
@Repository
public interface AuditRepository extends JpaRepository<AuditLog, Long> {

    // Spring Data JPA will automatically implement the 'save' method
    // that we use in the CitizenController.
}