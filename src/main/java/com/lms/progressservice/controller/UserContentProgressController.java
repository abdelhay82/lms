package com.lms.progressservice.controller;

import com.lms.progressservice.dto.UserContentProgressDTO;
import com.lms.progressservice.service.UserContentProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress/content")
@RequiredArgsConstructor
public class UserContentProgressController {

    private final UserContentProgressService service;

    @GetMapping("/{contentProgressId}")
    public ResponseEntity<UserContentProgressDTO> getContentProgress(@PathVariable Long contentProgressId) {
        return ResponseEntity.ok(service.getContentProgress(contentProgressId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserContentProgressDTO>> getUserContentProgress(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getUserContentProgress(userId));
    }

    @PutMapping("/{contentProgressId}/watch")
    public ResponseEntity<UserContentProgressDTO> trackWatch(
            @PathVariable Long contentProgressId,
            @RequestParam Long watchedSeconds) {
        return ResponseEntity.ok(service.trackWatch(contentProgressId, watchedSeconds));
    }

    @PutMapping("/{contentProgressId}/complete")
    public ResponseEntity<UserContentProgressDTO> completeContent(@PathVariable Long contentProgressId) {
        return ResponseEntity.ok(service.completeContent(contentProgressId));
    }
}
