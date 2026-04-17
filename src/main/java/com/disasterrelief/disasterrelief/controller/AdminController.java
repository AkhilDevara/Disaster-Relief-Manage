package com.disasterrelief.disasterrelief.controller;

import com.disasterrelief.disasterrelief.entity.AuditLog;
import com.disasterrelief.disasterrelief.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @GetMapping("/audit-logs")
    public List<AuditLog> getAllLogs() {
        // In a real app, you'd check if the user has 'ADMIN' or 'AUDITOR' role here
        return auditLogRepository.findAll();
    }
}