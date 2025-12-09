package com.bootcampproject.dto.request;

import com.bootcampproject.entity.BootcampState;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UpdateBootcampRequest {
    @NotBlank(message = "Bootcamp name is required")
    private String name;

    @NotNull(message = "Instructor ID is required")
    private Long instructorId;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @NotNull(message = "Bootcamp state is required")
    private BootcampState bootcampState;
}