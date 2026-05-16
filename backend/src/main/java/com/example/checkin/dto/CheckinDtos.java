package com.example.checkin.dto;

import lombok.Data;
import java.time.LocalDateTime;

public class CheckinDtos {

    @Data
    public static class CreateSessionRequest {
        private Long courseId;
        private Integer durationMinutes; // e.g., 10
    }

    @Data
    public static class SessionResponse {
        private Long id;
        private String code;
        private String courseName;
        private LocalDateTime expiresAt;
        private LocalDateTime createdAt;
        private String creatorName;

        public SessionResponse(Long id, String code, String courseName, LocalDateTime expiresAt, LocalDateTime createdAt, String creatorName) {
            this.id = id;
            this.code = code;
            this.courseName = courseName;
            this.expiresAt = expiresAt;
            this.createdAt = createdAt;
            this.creatorName = creatorName;
        }
    }

    @Data
    public static class CheckinRequest {
        private String code;
    }
}
