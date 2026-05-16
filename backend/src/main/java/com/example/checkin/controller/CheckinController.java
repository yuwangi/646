package com.example.checkin.controller;

import com.example.checkin.dto.CheckinDtos.*;
import com.example.checkin.service.CheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/checkin")
public class CheckinController {

    @Autowired
    private CheckinService checkinService;

    @PostMapping("/session")
    public ResponseEntity<SessionResponse> createSession(@RequestBody CreateSessionRequest request, HttpServletRequest httpRequest) {
        String username = (String) httpRequest.getAttribute("username");
        return ResponseEntity.ok(checkinService.createSession(request, username));
    }

    @PostMapping("/attend")
    public ResponseEntity<String> attend(@RequestBody CheckinRequest request, HttpServletRequest httpRequest) {
        String username = (String) httpRequest.getAttribute("username");
        checkinService.checkin(request.getCode(), username);
        return ResponseEntity.ok("Check-in successful");
    }

    @GetMapping("/sessions")
    public ResponseEntity<List<SessionResponse>> getAllSessions() {
        return ResponseEntity.ok(checkinService.getAllSessions());
    }
}
