package com.bootcampproject.dto.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CreateApplicantRequest extends CreateUserRequest {
    private String about;
}