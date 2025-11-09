package com.lms.progressservice.service;

import com.lms.progressservice.dto.UserCourseProgressDTO;
import com.lms.progressservice.entity.UserCourseProgress;

import java.util.List;

public interface UserCourseProgressService {
    UserCourseProgressDTO getProgress(Long progressId);
    List<UserCourseProgressDTO> getUserCourses(Long userId);
    UserCourseProgressDTO updateProgress(Long progressId,Integer completionPercentage);
    UserCourseProgressDTO  enrollCourse(UserCourseProgressDTO dto);
    UserCourseProgressDTO completeProgress(Long progressId);
}

