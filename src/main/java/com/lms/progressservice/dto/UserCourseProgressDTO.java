package com.lms.progressservice.dto;

import com.lms.progressservice.enums.CourseStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCourseProgressDTO {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "courseId is required")
    private Long courseId;

    private LocalDateTime enrollmentDate;

    private LocalDateTime lastAccessedDate;

    @Builder.Default
    private Integer completionPercentage = 0;

    @Builder.Default
    private Boolean certificateEarned = false;

    @Builder.Default
    private CourseStatus status = CourseStatus.IN_PROGRESS;

    private LocalDateTime updatedAt;

}
