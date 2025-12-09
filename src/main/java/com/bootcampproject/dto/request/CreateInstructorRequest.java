package com.bootcampproject.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CreateInstructorRequest extends CreateUserRequest {
    @NotBlank(message = "Company name is required")
    private String companyName;
}