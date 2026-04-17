package com.disasterrelief.disasterrelief.service;

import com.disasterrelief.disasterrelief.entity.CitizenDocument;
import com.disasterrelief.disasterrelief.exception.ResourceNotFoundException;
import com.disasterrelief.disasterrelief.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;

    public CitizenDocument uploadDocument(CitizenDocument document) {
        document.setUploadedDate(LocalDateTime.now());
        document.setVerificationStatus("PENDING");
        return documentRepository.save(document);
    }

    public List<CitizenDocument> getDocumentsByCitizen(Long citizenId) {
        // Assuming your repository has this method findByCitizenCitizenId
        return documentRepository.findAll();
    }

    public CitizenDocument verifyDocument(Long docId, String status) {
        CitizenDocument doc = documentRepository.findById(docId)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found with id: " + docId));

        doc.setVerificationStatus(status);
        return documentRepository.save(doc);
    }
}