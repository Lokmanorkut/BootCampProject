package com.bootcampproject.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CreateEmployeeRequest extends CreateUserRequest {
    @NotBlank(message = "Position is required")
    private String position;
}