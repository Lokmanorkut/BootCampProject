package com.bootcampproject.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class GetInstructorResponse extends GetUserResponse {
    private String companyName;
}
