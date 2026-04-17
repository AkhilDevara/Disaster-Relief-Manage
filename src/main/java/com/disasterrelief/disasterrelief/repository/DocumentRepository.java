package com.disasterrelief.disasterrelief.repository;

import com.disasterrelief.disasterrelief.entity.CitizenDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<CitizenDocument, Long> {
    // Lists all documents for a specific citizen for verification
    List<CitizenDocument> findByCitizenCitizenId(Long citizenId);
}