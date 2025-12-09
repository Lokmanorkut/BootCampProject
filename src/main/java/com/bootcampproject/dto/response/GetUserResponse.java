package com.bootcampproject.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class GetUserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String nationalityIdentity;
    private String email;
    private String role;
}