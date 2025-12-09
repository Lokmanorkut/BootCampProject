package com.bootcampproject.mapper;

import com.bootcampproject.dto.request.CreateBlacklistRequest;
import com.bootcampproject.dto.response.GetBlacklistResponse;
import com.bootcampproject.entity.Blacklist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BlacklistMapper {
    @Mapping(target = "id", ignore = true)
    Blacklist toEntity(CreateBlacklistRequest request);

    GetBlacklistResponse toResponse(Blacklist blacklist);
}