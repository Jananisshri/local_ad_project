package com.examly.springapp.service;

import com.examly.springapp.dto.LoginRequest;
import com.examly.springapp.dto.LoginResponse;
import com.examly.springapp.dto.RegisterRequest;
import com.examly.springapp.dto.UserResponseDTO;

public interface AuthService {

    UserResponseDTO register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}