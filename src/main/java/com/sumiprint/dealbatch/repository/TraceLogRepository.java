package com.sumiprint.dealbatch.repository;

import com.sumiprint.dealbatch.model.TraceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TraceLogRepository extends JpaRepository<TraceLog, Long> {



}
