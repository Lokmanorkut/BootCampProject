package com.bootcampproject.mapper;

import com.bootcampproject.dto.request.CreateApplicantRequest;
import com.bootcampproject.dto.response.GetApplicantResponse;
import com.bootcampproject.entity.Applicant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ApplicantMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "passwordSalt", ignore = true)
    @Mapping(target = "role", constant = "APPLICANT")
    Applicant toEntity(CreateApplicantRequest request);

    GetApplicantResponse toResponse(Applicant applicant);
}
