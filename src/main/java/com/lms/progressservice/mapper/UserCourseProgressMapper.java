package com.lms.progressservice.mapper;

import com.lms.progressservice.dto.UserCourseProgressDTO;
import com.lms.progressservice.entity.UserCourseProgress;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserCourseProgressMapper {

    public UserCourseProgressDTO fromEntity(UserCourseProgress entity);
    UserCourseProgress toEntity(UserCourseProgressDTO dto);
}
