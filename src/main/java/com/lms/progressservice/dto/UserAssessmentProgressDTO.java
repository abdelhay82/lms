package com.lms.progressservice.dto;

import com.lms.progressservice.enums.AssessmentStatus;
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
public class UserAssessmentProgressDTO {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "assessmentId is required")
    private Long assessmentId;

    @NotNull(message = "courseId is required")
    private Long courseId;

    @Builder.Default
    private Integer attempts = 0;

    private Double bestScore;
    private Double passingScore;

    @Enumerated(EnumType.STRING)
    private AssessmentStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
