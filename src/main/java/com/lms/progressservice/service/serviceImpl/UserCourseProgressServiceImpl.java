package com.lms.progressservice.service.serviceImpl;

import com.lms.progressservice.dto.UserCourseProgressDTO;
import com.lms.progressservice.entity.UserCourseProgress;
import com.lms.progressservice.enums.CourseStatus;
import com.lms.progressservice.exception.UserCourseProgressNotFoundException;
import com.lms.progressservice.mapper.UserCourseProgressMapper;
import com.lms.progressservice.repository.UserCourseProgressRepository;
import com.lms.progressservice.service.UserCourseProgressService;
import io.micrometer.core.instrument.Counter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserCourseProgressServiceImpl implements UserCourseProgressService {
    @Autowired
    private UserCourseProgressRepository repository;

    @Autowired
    private UserCourseProgressMapper mapper;

    @Autowired
    @Qualifier("counterProgressComplete")
    private Counter counter;

    @Override
    @Cacheable(value = "course_progress", key = "#progressId")
    public UserCourseProgressDTO getProgress(Long progressId) {
        UserCourseProgress courseProgress = repository.findById(progressId)
                .orElseThrow(() -> new UserCourseProgressNotFoundException(progressId));
        return mapper.fromEntity(courseProgress);
    }

    @Override
    @Cacheable(value = "user_courses", key = "#userId")
    public List<UserCourseProgressDTO> getUserCourses(Long userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(mapper::fromEntity)
                .toList();
    }

    @Override
    @CachePut(value = "course_progress", key = "#progressId")
    @CacheEvict(value = "user_courses", allEntries = true) // simplification pour éviter incohérence
    public UserCourseProgressDTO updateProgress(Long progressId, Integer completionPercentage) {
        UserCourseProgress courseProgress = repository.findById(progressId)
                .orElseThrow(() -> new UserCourseProgressNotFoundException(progressId));

        courseProgress.setCompletionPercentage(completionPercentage);
        courseProgress.setLastAccessedDate(LocalDateTime.now());

        if (completionPercentage >= 100) {
            courseProgress.setStatus(CourseStatus.COMPLETED);
            courseProgress.setCertificateEarned(true);
        }

        UserCourseProgress saved = repository.save(courseProgress);
        return mapper.fromEntity(saved);
    }

    @Override
    @CacheEvict(value = "user_courses", key = "#dto.userId")
    public UserCourseProgressDTO enrollCourse(UserCourseProgressDTO dto) {
        UserCourseProgress saved = repository.save(mapper.toEntity(dto));
        return mapper.fromEntity(saved);
    }

    @Override
    @CachePut(value = "course_progress", key = "#progressId")
    public UserCourseProgressDTO completeProgress(Long progressId) {
        counter.increment();
        return updateProgress(progressId, 100);
    }
}
