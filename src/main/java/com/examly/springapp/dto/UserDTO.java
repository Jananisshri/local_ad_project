package com.examly.springapp.dto;

import com.examly.springapp.enums.Role;
import lombok.Data;

@Data
public class UserDTO {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String professionalSummary;

    private String profilePhoto;

    private Role role;
}