package com.example.checkin.repository;

import com.example.checkin.entity.CheckinSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CheckinSessionRepository extends JpaRepository<CheckinSession, Long> {
    Optional<CheckinSession> findByCode(String code);
    List<CheckinSession> findByCourseId(Long courseId);
}
