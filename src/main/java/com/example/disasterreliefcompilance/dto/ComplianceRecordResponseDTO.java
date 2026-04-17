package com.example.disasterreliefcompilance.dto;


import lombok.*;
import com.example.disasterreliefcompilance.Enum.ComplianceResult;
import com.example.disasterreliefcompilance.Enum.ComplainceType;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceRecordResponseDTO {
    private Integer complianceId;
    private Integer entityId;
    private ComplainceType type;
    private ComplianceResult result;
    private LocalDateTime date;
    private Integer officerId;
    private String notes;
}