package com.example.checkin.repository;

import com.example.checkin.entity.CheckinRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CheckinRecordRepository extends JpaRepository<CheckinRecord, Long> {
    boolean existsBySessionIdAndStudentId(Long sessionId, Long studentId);
    List<CheckinRecord> findBySessionId(Long sessionId);
    List<CheckinRecord> findByStudentId(Long studentId);
}
