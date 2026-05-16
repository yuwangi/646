package com.example.checkin.service;

import com.example.checkin.dto.CheckinDtos.*;
import com.example.checkin.entity.*;
import com.example.checkin.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class CheckinService {

    @Autowired
    private CheckinSessionRepository sessionRepository;
    @Autowired
    private CheckinRecordRepository recordRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public SessionResponse createSession(CreateSessionRequest request, String username) {
        User creator = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        CheckinSession session = new CheckinSession();
        session.setCourse(course);
        session.setCreator(creator);
        session.setCreatedAt(LocalDateTime.now());
        session.setExpiresAt(LocalDateTime.now().plusMinutes(request.getDurationMinutes()));
        
        // Generate 6 digit code
        String code = String.format("%06d", new Random().nextInt(999999));
        // Ensure uniqueness (simple retry logic could be added here, but rare collision)
        session.setCode(code);

        sessionRepository.save(session);
        return new SessionResponse(session.getId(), session.getCode(), course.getName(), session.getExpiresAt(), session.getCreatedAt(), creator.getFullName());
    }

    @Transactional
    public void checkin(String code, String username) {
        User student = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        CheckinSession session = sessionRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Invalid Check-in Code"));

        if (session.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Check-in session expired");
        }

        if (recordRepository.existsBySessionIdAndStudentId(session.getId(), student.getId())) {
            throw new RuntimeException("You have already checked in");
        }

        CheckinRecord record = new CheckinRecord();
        record.setSession(session);
        record.setStudent(student);
        record.setCheckinTime(LocalDateTime.now());
        record.setStatus("SUCCESS");

        recordRepository.save(record);
    }

    public List<SessionResponse> getAllSessions() {
        return sessionRepository.findAll().stream()
                .map(s -> new SessionResponse(s.getId(), s.getCode(), s.getCourse().getName(), s.getExpiresAt(), s.getCreatedAt(), s.getCreator().getFullName()))
                .collect(Collectors.toList());
    }
}
