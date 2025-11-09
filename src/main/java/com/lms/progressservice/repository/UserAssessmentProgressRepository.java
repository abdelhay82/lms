package com.lms.progressservice.repository;

import com.lms.progressservice.entity.UserAssessmentProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserAssessmentProgressRepository extends JpaRepository<UserAssessmentProgress, Long> {
    Optional<UserAssessmentProgress> findByUserIdAndAssessmentId(Long userId, Long assessmentId);
    List<UserAssessmentProgress> findByUserId(Long userId);
    List<UserAssessmentProgress> findByAssessmentId(Long assessmentId);
}
