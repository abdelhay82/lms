package com.lms.progressservice.mapper;

import com.lms.progressservice.dto.UserAssessmentProgressDTO;
import com.lms.progressservice.entity.UserAssessmentProgress;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserAssessmentProgressMapper {

    public UserAssessmentProgressDTO fromEntity(UserAssessmentProgress entity);
    UserAssessmentProgress toEntity(UserAssessmentProgressDTO dto);
}
