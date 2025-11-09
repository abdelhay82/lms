package com.lms.progressservice.service;

import com.lms.progressservice.dto.UserAssessmentProgressDTO;

import java.util.List;

public interface UserAssessmentProgressService {
    UserAssessmentProgressDTO getAssessmentProgress(Long assessmentProgressId);
    List<UserAssessmentProgressDTO> getUserAssessmentProgress(Long userId);
    UserAssessmentProgressDTO recordAttempt(Long assessmentProgressId, Double score);
    UserAssessmentProgressDTO passAssessment(Long assessmentProgressId);
}

