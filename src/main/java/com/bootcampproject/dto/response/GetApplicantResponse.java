package com.bootcampproject.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class GetApplicantResponse extends GetUserResponse {
    private String about;
}