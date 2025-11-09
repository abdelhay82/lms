package com.lms.progressservice.controller;

import com.lms.progressservice.dto.UserAssessmentProgressDTO;
import com.lms.progressservice.service.UserAssessmentProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress/assessment")
@RequiredArgsConstructor
public class UserAssessmentProgressController {

    private final UserAssessmentProgressService service;

    @GetMapping("/{assessmentProgressId}")
    public ResponseEntity<UserAssessmentProgressDTO> getAssessmentProgress(@PathVariable Long assessmentProgressId) {
        return ResponseEntity.ok(service.getAssessmentProgress(assessmentProgressId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserAssessmentProgressDTO>> getUserAssessmentProgress(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getUserAssessmentProgress(userId));
    }

    @PostMapping("/{assessmentProgressId}/attempt")
    public ResponseEntity<UserAssessmentProgressDTO> recordAttempt(
            @PathVariable Long assessmentProgressId,
            @RequestParam Double score) {
        return ResponseEntity.ok(service.recordAttempt(assessmentProgressId, score));
    }

    @PutMapping("/{assessmentProgressId}/pass")
    public ResponseEntity<UserAssessmentProgressDTO> passAssessment(@PathVariable Long assessmentProgressId) {
        return ResponseEntity.ok(service.passAssessment(assessmentProgressId));
    }
}
