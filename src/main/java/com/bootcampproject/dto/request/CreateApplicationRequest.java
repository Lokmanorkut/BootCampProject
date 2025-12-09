package com.bootcampproject.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateApplicationRequest {
    @NotNull(message = "Applicant ID is required")
    private Long applicantId;

    @NotNull(message = "Bootcamp ID is required")
    private Long bootcampId;
}