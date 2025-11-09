package com.lms.progressservice.repository;

import com.lms.progressservice.entity.UserContentProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserContentProgressRepository extends JpaRepository<UserContentProgress, Long> {
    Optional<UserContentProgress> findByUserIdAndContentId(Long userId, Long contentId);
    List<UserContentProgress> findByUserId(Long userId);
    List<UserContentProgress> findByCourseId(Long courseId);
}
