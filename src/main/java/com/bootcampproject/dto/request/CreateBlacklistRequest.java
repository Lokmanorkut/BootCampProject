package com.bootcampproject.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateBlacklistRequest {
    @NotBlank(message = "Reason is required")
    private String reason;

    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Applicant ID is required")
    private Long applicantId;
}