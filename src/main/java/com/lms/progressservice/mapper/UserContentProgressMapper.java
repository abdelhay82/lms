package com.lms.progressservice.mapper;

import com.lms.progressservice.dto.UserContentProgressDTO;
import com.lms.progressservice.entity.UserContentProgress;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserContentProgressMapper {

    public UserContentProgressDTO fromEntity(UserContentProgress entity);
    UserContentProgress toEntity(UserContentProgressDTO dto);
}
