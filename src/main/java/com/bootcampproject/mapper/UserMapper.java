package com.bootcampproject.mapper;

import com.bootcampproject.dto.request.CreateUserRequest;
import com.bootcampproject.dto.response.GetUserResponse;
import com.bootcampproject.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "passwordSalt", ignore = true)
    @Mapping(target = "role", ignore = true)
    User toEntity(CreateUserRequest request);

    GetUserResponse toResponse(User user);
}
