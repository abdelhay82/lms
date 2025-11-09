package com.lms.progressservice.dto;

import com.lms.progressservice.enums.ContentStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserContentProgressDTO {
    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "contentId is required")
    private Long contentId;

    @NotNull(message = "courseId is required")
    private Long courseId;

    @Builder.Default
    private Long watchedSeconds = 0L;

    @NotNull(message = "totalSeconds is required")
    private Long totalSeconds;

    @Builder.Default
    private Double watchedPercentage = 0.0;

    private LocalDateTime completedAt;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ContentStatus status = ContentStatus.NOT_STARTED;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
