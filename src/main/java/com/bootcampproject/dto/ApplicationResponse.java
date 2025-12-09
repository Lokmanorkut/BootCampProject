package com.bootcampproject.dto;
import com.bootcampproject.entity.ApplicationState;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicationResponse {
    private int id;
    private int applicantId;
    private int bootcampId;
    private ApplicationState state;
}
