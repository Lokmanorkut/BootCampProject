package com.bootcampproject.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class GetBlacklistResponse {
    private Long id;
    private String reason;
    private LocalDate date;
    private Long applicantId;
}