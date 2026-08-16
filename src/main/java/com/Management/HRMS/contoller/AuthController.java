package com.Management.HRMS.contoller;

import com.Management.HRMS.dto.LoginRequest;
import com.Management.HRMS.dto.LoginResponse;
import com.Management.HRMS.dto.RegisterRequest;
import com.Management.HRMS.dto.RoleChangeRequest;
import com.Management.HRMS.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        authService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
    @PutMapping("/updateRole/{userId}")
    public ResponseEntity<String> changeRole(@PathVariable Long userId, @RequestBody RoleChangeRequest request) {
        authService.changeUserRole(userId, request.getNewRole());
        return ResponseEntity.ok("Role updated successfully");
    }
}
