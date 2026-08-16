package com.Management.HRMS.serviceImpl;

import com.Management.HRMS.dto.LoginRequest;
import com.Management.HRMS.dto.LoginResponse;
import com.Management.HRMS.dto.RegisterRequest;
import com.Management.HRMS.entity.Employee;
import com.Management.HRMS.entity.User;
import com.Management.HRMS.enums.Role;
import com.Management.HRMS.exceptions.GlobalException;
import com.Management.HRMS.jwt.JwtUtils;
import com.Management.HRMS.repository.EmployeeRepository;
import com.Management.HRMS.repository.UserRepository;
import com.Management.HRMS.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(AuthenticationManager authenticationManager, JwtUtils jwtUtils,
                           EmployeeRepository employeeRepository, UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void registerUser(RegisterRequest request) {
        Employee matchingEmployee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new GlobalException.ResourceNotFoundException(
                                "Employee does not exist with this email" + request.getEmail()));
        if (matchingEmployee.getUser() != null) {
            throw new GlobalException.DuplicateResourceException(
                    "Login already exists for this employee.");
        }
        User user = new User();
        user.setUserEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.EMPLOYEE);
        matchingEmployee.setUser(user);
        User savedUser = userRepository.save(user);
        employeeRepository.save(matchingEmployee);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication;
        try{
            authentication=authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        }catch (AuthenticationException e){
            throw new GlobalException.BadRequestException("Invalid email and password");
        }
        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String jwtToken = jwtUtils.generateTokenFromUserName(userDetails);

        String role = userDetails.getAuthorities()
                .stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse(null);

        return new LoginResponse(jwtToken, userDetails.getUsername(), role);
    }

    @Override
    public void changeUserRole(Long userId, Role newRole) {
        Optional<User> existUser=userRepository.findById(userId);
        if(existUser.isEmpty()){
            throw new GlobalException
                    .ResourceNotFoundException(
                            "User doesn't exist with this ID: "
                                    +userId);
        }
        User user=existUser.get();
        user.setRole(newRole);
        userRepository.save(user);
    }
}
