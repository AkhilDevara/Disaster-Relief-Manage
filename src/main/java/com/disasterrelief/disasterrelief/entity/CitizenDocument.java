package com.disasterrelief.disasterrelief.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "citizen_documents")
@Data
public class CitizenDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;

    private String docType; // IDProof, Residence
    private String fileUri; // Path to the file
    private String verificationStatus; // Pending, Verified, Rejected
    private LocalDateTime uploadedDate;

    @ManyToOne
    @JoinColumn(name = "citizen_id")
    private Citizen citizen;
}