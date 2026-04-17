package com.disasterrelief.disasterrelief.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId; // The unique ID for this specific log entry

    private Long userId; // The ID of the user who performed the action (fixes your error)

    private String action; // e.g., "REPORT_DISASTER"

    private String resource; // e.g., "Disaster ID: 5"

    private LocalDateTime timestamp;
}