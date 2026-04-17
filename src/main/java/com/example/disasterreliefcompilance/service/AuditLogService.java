package com.example.disasterreliefcompilance.service;


import com.example.disasterreliefcompilance.entity.AuditLog;
import com.example.disasterreliefcompilance.dao.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditLogService {

    private final AuditLogRepository auditRepo;

    @Autowired
    public AuditLogService(AuditLogRepository auditRepo) {
        this.auditRepo = auditRepo;
    }

    /**
     * This method fixes the "cannot find symbol" error in the Controller.
     */
    public AuditLog logAction(AuditLog log) {
        if (log.getTimestamp() == null) {
            log.setTimestamp(LocalDateTime.now());
        }
        return auditRepo.save(log);
    }

    /**
     * Standardized logging method for internal service use.
     */
    public void quickLog(String action, String resourceName, String details) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setResource(resourceName);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());
        auditRepo.save(log);
    }

    public List<AuditLog> getAllLogs() {
        return auditRepo.findAll();
    }
}