package com.lms.progressservice.entity;

import com.lms.progressservice.enums.CourseStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_course_progress")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCourseProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long courseId;

    private LocalDateTime enrollmentDate;

    private LocalDateTime lastAccessedDate;

    @Builder.Default
    private Integer completionPercentage = 0;

    @Builder.Default
    private Boolean certificateEarned = false;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private CourseStatus status = CourseStatus.IN_PROGRESS;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        enrollmentDate = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}