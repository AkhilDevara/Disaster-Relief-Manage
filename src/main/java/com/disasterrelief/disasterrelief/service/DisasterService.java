package com.disasterrelief.disasterrelief.service;

import com.disasterrelief.disasterrelief.entity.Disaster;
import com.disasterrelief.disasterrelief.exception.ResourceNotFoundException;
import com.disasterrelief.disasterrelief.repository.DisasterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisasterService {

    private final DisasterRepository disasterRepository;
    private final AuditService auditService; // Injecting the service we just fixed

    /**
     * Fetch all disasters from the database
     */
    public List<Disaster> getAllDisasters() {
        return disasterRepository.findAll();
    }

    /**
     * Logic for a Citizen to report a new disaster
     */
    public Disaster reportDisaster(Disaster disaster) {
        disaster.setStatus("PENDING");
        Disaster savedDisaster = disasterRepository.save(disaster);

        // Call the central AuditService to log this action
        // We pass null for userId for now until your SecurityContext is fully linked
        auditService.logAction(
                null,
                "REPORT_DISASTER",
                "Type: " + savedDisaster.getType() + " at " + savedDisaster.getLocation()
        );

        return savedDisaster;
    }

    /**
     * Logic for an Officer/Admin to update the status (e.g., to RESOLVED)
     */
    public Disaster updateDisasterStatus(Long id, String status) {
        Disaster disaster = disasterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Disaster not found with id: " + id));

        String oldStatus = disaster.getStatus();
        disaster.setStatus(status);
        Disaster updated = disasterRepository.save(disaster);

        // Log the status change
        auditService.logAction(
                null,
                "UPDATE_STATUS",
                "Disaster ID: " + id + " changed from " + oldStatus + " to " + status
        );

        return updated;
    }

    /**
     * Find a specific disaster by ID
     */
    public Disaster getDisasterById(Long id) {
        return disasterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Disaster not found with id: " + id));
    }
}