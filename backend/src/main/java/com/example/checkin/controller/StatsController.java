package com.example.checkin.controller;

import com.example.checkin.repository.CheckinRecordRepository;
import com.example.checkin.repository.CourseRepository;
import com.example.checkin.repository.UserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private CheckinRecordRepository recordRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStats> getDashboardStats() {
        DashboardStats stats = new DashboardStats();
        stats.setTotalUsers(userRepository.count());
        stats.setTotalCourses(courseRepository.count());
        stats.setTotalCheckins(recordRepository.count());
        return ResponseEntity.ok(stats);
    }

    @Data
    public static class DashboardStats {
        private long totalUsers;
        private long totalCourses;
        private long totalCheckins;
    }
}
