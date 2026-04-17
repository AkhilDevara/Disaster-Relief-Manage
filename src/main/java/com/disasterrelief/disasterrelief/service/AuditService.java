package com.disasterrelief.disasterrelief.service;

import com.disasterrelief.disasterrelief.entity.AuditLog;
import com.disasterrelief.disasterrelief.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor // Replaces @Autowired for better practice
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public void logAction(Long userId, String action, String resource) {
        AuditLog log = AuditLog.builder()
                .userId(userId)
                .action(action)
                .resource(resource)
                .timestamp(LocalDateTime.now())
                .build();
        auditLogRepository.save(log);
    }
}