package com.lms.progressservice.service;

import com.lms.progressservice.dto.UserContentProgressDTO;

import java.util.List;

public interface UserContentProgressService {
    UserContentProgressDTO trackWatch(Long contentProgressId, Long watchedSeconds);
    UserContentProgressDTO getContentProgress(Long contentProgressId);
    UserContentProgressDTO completeContent(Long contentProgressId);
    List<UserContentProgressDTO> getUserContentProgress(Long userId);
}

