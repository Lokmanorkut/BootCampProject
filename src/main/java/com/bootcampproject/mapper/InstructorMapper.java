package com.bootcampproject.mapper;

import com.bootcampproject.dto.request.CreateInstructorRequest;
import com.bootcampproject.dto.response.GetInstructorResponse;
import com.bootcampproject.entity.Instructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InstructorMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "passwordSalt", ignore = true)
    @Mapping(target = "role", constant = "INSTRUCTOR")
    Instructor toEntity(CreateInstructorRequest request);

    GetInstructorResponse toResponse(Instructor instructor);
}