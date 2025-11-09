package com.lms.progressservice.service.serviceImpl;

import com.lms.progressservice.dto.UserContentProgressDTO;
import com.lms.progressservice.entity.UserContentProgress;
import com.lms.progressservice.enums.ContentStatus;
import com.lms.progressservice.exception.UserContentProgressNotFoundException;
import com.lms.progressservice.mapper.UserContentProgressMapper;
import com.lms.progressservice.repository.UserContentProgressRepository;
import com.lms.progressservice.service.UserContentProgressService;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class UserContentProgressServiceImpl implements UserContentProgressService {

    @Autowired
    private UserContentProgressRepository repository;

    @Autowired
    private UserContentProgressMapper mapper;

    @Autowired
    @Qualifier("counterContentComplete")
    private Counter counter;


    @Override
    @Cacheable(value = "content_progress", key = "#contentProgressId")
    public UserContentProgressDTO getContentProgress(Long contentProgressId) {
        UserContentProgress progress = repository.findById(contentProgressId)
                .orElseThrow(() -> new UserContentProgressNotFoundException(contentProgressId));
        return mapper.fromEntity(progress);
    }

    @Override
    @Cacheable(value = "userContentProgress", key = "#userId")
    public List<UserContentProgressDTO> getUserContentProgress(Long userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(mapper::fromEntity)
                .toList();
    }

    @Override
    @CachePut(value = "content_progress", key ="#contentProgressId" )
    @CacheEvict(value = "user-content", key = "#result.userId")
    public UserContentProgressDTO trackWatch(Long contentProgressId, Long watchedSeconds) {
        UserContentProgress progress = repository.findById(contentProgressId)
                .orElseThrow(() -> new UserContentProgressNotFoundException(contentProgressId));

        progress.setWatchedSeconds(watchedSeconds);

        // Calcule %
        double percentage = (watchedSeconds.doubleValue() / progress.getTotalSeconds()) * 100;
        progress.setWatchedPercentage(percentage);

        // Si 90%+ → COMPLETED
        if (percentage >= 90) {
            progress.setStatus(ContentStatus.COMPLETED);
            progress.setCompletedAt(LocalDateTime.now());
        } else {
            progress.setStatus(ContentStatus.IN_PROGRESS);
        }

        UserContentProgress saved = repository.save(progress);
        return mapper.fromEntity(saved);
    }

    @Override
    @CachePut(value = "content_progress", key ="#contentProgressId" )
    @CacheEvict(value = "user_content", key = "#result.userId")
    public UserContentProgressDTO completeContent(Long contentProgressId) {
        counter.increment();
        return trackWatch(contentProgressId,
                repository.findById(contentProgressId)
                        .orElseThrow(() -> new UserContentProgressNotFoundException(contentProgressId))
                        .getTotalSeconds());
    }
}