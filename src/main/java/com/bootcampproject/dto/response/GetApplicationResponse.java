package com.bootcampproject.dto.response;

import com.bootcampproject.entity.ApplicationState;
import lombok.Data;

@Data
public class GetApplicationResponse {
    private Long id;
    private Long applicantId;
    private Long bootcampId;
    private ApplicationState applicationState;
}
