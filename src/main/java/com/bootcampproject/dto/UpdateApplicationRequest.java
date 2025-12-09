package com.bootcampproject.dto;
import com.bootcampproject.entity.ApplicationState;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class UpdateApplicationRequest {
    private int id;
    private int applicantId;
    private int bootcampId;
    private ApplicationState state;

}
