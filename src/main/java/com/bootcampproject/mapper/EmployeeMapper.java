package com.bootcampproject.mapper;

import com.bootcampproject.dto.request.CreateEmployeeRequest;
import com.bootcampproject.dto.response.GetEmployeeResponse;
import com.bootcampproject.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "passwordSalt", ignore = true)
    @Mapping(target = "role", constant = "EMPLOYEE")
    Employee toEntity(CreateEmployeeRequest request);

    GetEmployeeResponse toResponse(Employee employee);
}
