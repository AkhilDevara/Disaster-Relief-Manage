package com.example.disasterrelief35.dao;

import com.example.disasterrelief35.entity.RecoveryProgram;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface RecoveryProgramRepository extends JpaRepository<RecoveryProgram, Integer> {

}