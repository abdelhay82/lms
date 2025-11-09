package com.lms.progressservice.controller;

import com.lms.progressservice.dto.UserCourseProgressDTO;
import com.lms.progressservice.service.UserCourseProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
public class UserCourseProgressController {

    private final UserCourseProgressService service;

    @GetMapping("/{progressId}")
    public ResponseEntity<UserCourseProgressDTO> getProgress(@PathVariable Long progressId){
        return ResponseEntity.ok().body(service.getProgress(progressId));
    }

    @GetMapping("user/{userCourseId}")
    public ResponseEntity<List<UserCourseProgressDTO>> getUserCourses(@PathVariable Long userCourseId){
        return ResponseEntity.ok(service.getUserCourses(userCourseId));
    }

    @PutMapping("/{progressId}")
    public ResponseEntity<UserCourseProgressDTO> updateProgress(@PathVariable Long progressId, @RequestParam Integer completionPercentage){
        return ResponseEntity.ok(service.updateProgress(progressId,completionPercentage));
    }

    @PostMapping
    public ResponseEntity<UserCourseProgressDTO> enrollCourse(@RequestBody UserCourseProgressDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.enrollCourse(dto));
    }

    @PutMapping("/completeProgress/{progressId}")
    public ResponseEntity<UserCourseProgressDTO> completeProgress(@PathVariable Long progressId){
        return ResponseEntity.ok(service.completeProgress(progressId));
    }
}
