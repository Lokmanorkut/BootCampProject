package com.bootcampproject.dto.request;

import com.bootcampproject.entity.ApplicationState;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateApplicationRequest {
    @NotNull(message = "Application state is required")
    private ApplicationState applicationState;
}