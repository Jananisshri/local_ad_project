package com.examly.springapp.dto;

import com.examly.springapp.enums.Role;
import lombok.Data;

@Data
public class RegisterRequest {

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String phoneNumber;

    private Role role;

}