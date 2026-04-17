package com.example.disasterreliefcompilance.dao;

import com.example.disasterreliefcompilance.entity.ComplianceRecord;
import com.example.disasterreliefcompilance.entity.User;
import com.example.disasterreliefcompilance.Enum.ComplianceResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplianceRecordRepository extends JpaRepository<ComplianceRecord, Integer> {
    List<ComplianceRecord> findByOfficer(User officer);
    List<ComplianceRecord> findByResult(ComplianceResult result);
    List<ComplianceRecord> findByEntityId(Integer entityId);
}