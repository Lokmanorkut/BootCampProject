package com.bootcampproject.mapper;

import com.bootcampproject.dto.request.CreateBootcampRequest;
import com.bootcampproject.dto.request.UpdateBootcampRequest;
import com.bootcampproject.dto.response.GetBootcampResponse;
import com.bootcampproject.entity.Bootcamp;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BootcampMapper {
    @Mapping(target = "id", ignore = true)
    Bootcamp toEntity(CreateBootcampRequest request);

    GetBootcampResponse toResponse(Bootcamp bootcamp);

    @Mapping(target = "id", ignore = true)
    void updateEntity(UpdateBootcampRequest request, @MappingTarget Bootcamp bootcamp);
}
