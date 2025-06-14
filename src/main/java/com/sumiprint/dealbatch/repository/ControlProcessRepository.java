package com.sumiprint.dealbatch.repository;

import com.sumiprint.dealbatch.model.ControlProcess;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ControlProcessRepository extends JpaRepository<ControlProcess, Long> {

    @Transactional
    @Modifying
    @Query(value="UPDATE CONTROL_PROCESS SET LASTDATE = ?1, LASTID = ?2 WHERE PROCESS = ?3",nativeQuery = true)
    int updateControl(LocalDateTime lastDate, Long contactId, String process);

}
