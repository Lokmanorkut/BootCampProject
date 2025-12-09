package com.bootcampproject.mapper;

import com.bootcampproject.dto.request.CreateApplicationRequest;
import com.bootcampproject.dto.response.GetApplicationResponse;
import com.bootcampproject.entity.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "applicationState", constant = "PENDING")
    Application toEntity(CreateApplicationRequest request);

    GetApplicationResponse toResponse(Application application);
}