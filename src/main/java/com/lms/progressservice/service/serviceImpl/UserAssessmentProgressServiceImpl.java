package com.lms.progressservice.service.serviceImpl;

import com.lms.progressservice.dto.UserAssessmentProgressDTO;
import com.lms.progressservice.entity.UserAssessmentProgress;
import com.lms.progressservice.enums.AssessmentStatus;
import com.lms.progressservice.exception.UserAssessmentProgressNotFoundException;
import com.lms.progressservice.mapper.UserAssessmentProgressMapper;
import com.lms.progressservice.repository.UserAssessmentProgressRepository;
import com.lms.progressservice.service.UserAssessmentProgressService;

import io.micrometer.core.instrument.Counter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class UserAssessmentProgressServiceImpl implements UserAssessmentProgressService {

    @Autowired
    private UserAssessmentProgressRepository repository;

    @Autowired
    private  UserAssessmentProgressMapper mapper;

    @Autowired
    @Qualifier("counterPassAssessment")
    private  Counter counter;

    @Override
    @Cacheable(value ="assessment_progress", key = "#assessmentProgressId")
    public UserAssessmentProgressDTO getAssessmentProgress(Long assessmentProgressId) {
        UserAssessmentProgress progress = repository.findById(assessmentProgressId)
                .orElseThrow(() -> new UserAssessmentProgressNotFoundException(assessmentProgressId));
        return mapper.fromEntity(progress);
    }

    @Override
    @Cacheable(value = "user_assessment_progress", key = "#userId" )
    public List<UserAssessmentProgressDTO> getUserAssessmentProgress(Long userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(mapper::fromEntity)
                .toList();
    }

    @Override
    @CachePut(value = "assessment_progress", key = "#assessmentProgressId")
    @CacheEvict(value = "user_assessment_progress", key = "#result.userId")
    public UserAssessmentProgressDTO recordAttempt(Long assessmentProgressId, Double score) {
        UserAssessmentProgress progress = repository.findById(assessmentProgressId)
                .orElseThrow(() -> new UserAssessmentProgressNotFoundException(assessmentProgressId));

        // Incrément attempts
        progress.setAttempts(progress.getAttempts() + 1);

        // Met à jour bestScore si mieux
        if (score > (progress.getBestScore() != null ? progress.getBestScore() : 0)) {
            progress.setBestScore(score);
        }

        // Vérify si passed
        if (score >= progress.getPassingScore()) {
            progress.setStatus(AssessmentStatus.PASSED);
        } else {
            progress.setStatus(AssessmentStatus.FAILED);
        }

        UserAssessmentProgress saved = repository.save(progress);
        return mapper.fromEntity(saved);
    }

    @Override
    @CachePut(value = "assessment_progress", key = "#assessmentProgressId")
    @CacheEvict(value = "user_assessment_progress", key = "#result.userId")
    public UserAssessmentProgressDTO passAssessment(Long assessmentProgressId) {
        UserAssessmentProgress progress = repository.findById(assessmentProgressId)
                .orElseThrow(() -> new UserAssessmentProgressNotFoundException(assessmentProgressId));

        progress.setStatus(AssessmentStatus.PASSED);
        UserAssessmentProgress saved = repository.save(progress);
        counter.increment();
        return mapper.fromEntity(saved);
    }
}
