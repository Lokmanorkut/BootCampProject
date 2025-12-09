package com.bootcampproject.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateBootcampRequest {
    private String firstName;
    private String lastName;
    private LocalDate dateofBirth;
    private String nationalityIdentity;
    private String email;
    private String passwordHash;
    private String passwordSalt;
    private String position;
}
