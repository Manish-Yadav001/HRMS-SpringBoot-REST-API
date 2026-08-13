package com.Management.HRMS.service;

import com.Management.HRMS.dto.LoginRequest;
import com.Management.HRMS.dto.LoginResponse;
import com.Management.HRMS.dto.RegisterRequest;
import org.springframework.stereotype.Component;

@Component
public interface AuthService {
    void registerUser(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
