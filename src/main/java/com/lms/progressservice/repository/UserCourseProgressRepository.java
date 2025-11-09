package com.lms.progressservice.repository;

import com.lms.progressservice.entity.UserCourseProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserCourseProgressRepository extends JpaRepository<UserCourseProgress, Long> {
    Optional<UserCourseProgress> findByUserIdAndCourseId(Long userId, Long courseId);
    List<UserCourseProgress> findByUserId(Long userId);
    List<UserCourseProgress> findByCourseId(Long courseId);
}
