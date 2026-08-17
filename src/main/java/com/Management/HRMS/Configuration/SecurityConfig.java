package com.Management.HRMS.Configuration;


import com.Management.HRMS.entity.User;
import com.Management.HRMS.enums.Role;
import com.Management.HRMS.jwt.AuthEntryPointJwt;
import com.Management.HRMS.jwt.AuthTokenFilter;
import com.Management.HRMS.jwt.MyUserDetailsService;
import com.Management.HRMS.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final AuthEntryPointJwt unauthorizedHandler;
    private final MyUserDetailsService myUserDetailsServices;

    @Value("${app.admin.email}")
    private String adminEmailProperty;

    @Value("${app.admin.password}")
    private String adminPasswordProperty;
    public SecurityConfig(AuthEntryPointJwt unauthorizedHandler,  MyUserDetailsService myUserDetailsServices) {
        this.unauthorizedHandler = unauthorizedHandler;
        this.myUserDetailsServices = myUserDetailsServices;
    }

    @Bean
    public AuthTokenFilter authenticationTokenFilter() {
        return new AuthTokenFilter();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(request -> request

                        .requestMatchers("/login", "/register", "/error").permitAll()

                        .requestMatchers(
                                "/createEmployee",
                                "/getEmpById/**",
                                "/getAllEmployee",
                                "/updateEmployee/**",
                                "/employeeTerminate/**",
                                "/empBydepartment/**",
                                "/createDepartment",
                                "/getAllDepartment",
                                "/getDepartmentById/**",
                                "/updateDepartment/**",
                                "/deleteDepartment/**",
                                "/updateRole/**"
                        ).hasAnyRole("ADMIN")

                        .requestMatchers(
                                "/createEmployee",
                                "/getEmpById/**",
                                "/getAllEmployee",
                                "/updateEmployee/**",
                                "/employeeTerminate/**",
                                "/empBydepartment/**",
                                "/getAllDepartment",
                                "/getDepartmentById/**"
                        ).hasAnyRole("HR")

                        .requestMatchers("/checkIn/**",
                                "/checkOut/**")
                        .hasAnyRole("EMPLOYEE", "MANAGER", "HR", "ADMIN")

                        .requestMatchers("/monthlyAttendance/**")
                        .hasAnyRole("EMPLOYEE", "MANAGER", "HR", "ADMIN")
                        .requestMatchers("/leaves/apply/**").hasAnyRole("EMPLOYEE", "MANAGER", "HR", "ADMIN")
                        .requestMatchers("/leaves/*/manager-approve/**",
                                "/pendingApprovals/{managerId}").hasRole("MANAGER")
                        .requestMatchers("/leaves/*/hr-approve/**"
                                ,"/leaves/{leaveId}/hrApprove/{hrId}").hasRole("HR")
                        .requestMatchers("/leaves/*/reject").hasAnyRole("MANAGER", "HR")
                        .requestMatchers("/leaves/history/**",
                                "/leaveHistory/{employeeId}").hasAnyRole("EMPLOYEE", "MANAGER", "HR", "ADMIN")
                        .requestMatchers("/leaves/pending-approvals/**").hasRole("MANAGER")
                        .requestMatchers("/payroll/generate/**").hasRole("ADMIN")
                        .requestMatchers("/payroll/payslip/**", "/payroll/history/**")
                        .hasAnyRole("EMPLOYEE", "MANAGER", "HR", "ADMIN")

                        .anyRequest().authenticated())

                .sessionManagement(
                        session ->
                                session.sessionCreationPolicy(
                                        SessionCreationPolicy.STATELESS
                                ))
                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(unauthorizedHandler))

                .headers(headers ->
                        headers.frameOptions(frameOptions ->
                                frameOptions.sameOrigin()))
                .csrf(csrf -> csrf.disable())
                .addFilterBefore(authenticationTokenFilter(),
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(myUserDetailsServices);
        // provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());  -> use when we want to set password in simple text
        provider.setPasswordEncoder(new BCryptPasswordEncoder(10));
        return provider;
    }
    @Bean
    public CommandLineRunner initAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String adminEmail = adminEmailProperty;
            if (userRepository.findByUserEmail(adminEmail) == null) {
                User admin = new User();
                admin.setUserEmail(adminEmail);
                admin.setPassword(passwordEncoder.encode(adminPasswordProperty));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
                System.out.println(">>> DEFAULT ADMIN CREATED <<<");
            }
        };
    }
    }

