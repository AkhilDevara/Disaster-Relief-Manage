package com.disasterrelief.disasterrelief.controller;

import com.disasterrelief.disasterrelief.entity.AuditLog;
import com.disasterrelief.disasterrelief.entity.Citizen;
import com.disasterrelief.disasterrelief.repository.AuditLogRepository;
import com.disasterrelief.disasterrelief.service.CitizenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/citizens")
public class CitizenController {

    @Autowired
    private CitizenService citizenService;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @PostMapping("/register")
    public ResponseEntity<String> registerCitizen(@RequestBody Citizen citizen, @RequestParam Long userId) {

        // Fix for 'savedCitizen' is never used:
        // We call the service directly without assigning it to a variable
        // since the Service handles the database saving logic.
        citizenService.registerCitizen(citizen, userId);

        // 4.1 COMPLIANCE: Record Audit Log Entry
        AuditLog log = new AuditLog();
        log.setAction("CITIZEN_REGISTRATION");
        log.setResource("/api/citizens/register");
        log.setTimestamp(LocalDateTime.now());
        log.setUserId(userId);

        auditLogRepository.save(log);

        return ResponseEntity.ok("Citizen profile created successfully and action logged in Audit table.");
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<Citizen> getProfile(@PathVariable Long userId) {
        return citizenService.getProfileByUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}