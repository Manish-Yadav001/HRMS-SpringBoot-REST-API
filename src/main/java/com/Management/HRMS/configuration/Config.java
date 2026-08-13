package com.Management.HRMS.configuration;


import com.Management.HRMS.entity.User;
import com.Management.HRMS.enums.Role;
import com.Management.HRMS.jwt.AuthEntryPointJwt;
import com.Management.HRMS.jwt.AuthTokenFilter;
import com.Management.HRMS.jwt.MyUserDetailsService;
import com.Management.HRMS.repository.UserRepository;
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
public class Config {
    private final AuthEntryPointJwt unauthorizedHandler;
    private final MyUserDetailsService myUserDetailsServices;

    public Config(AuthEntryPointJwt unauthorizedHandler, MyUserDetailsService myUserDetailsServices) {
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

                        .requestMatchers("/registerUser", "/signin"
                                ,"/error").permitAll()

                        .requestMatchers("/registerAdmin","/deleteUser/{userId}","/getAllUser",
                                "/addProduct","/deleteProduct/{id}","/updateProduct/{name}").hasRole("ADMIN")

                        .requestMatchers("/placeOrder","/getOrderDetails/{id}",
                                "/userOrderDetails/{id}","/cancelOrder/{id}","/getAllProducts").hasAnyRole("ADMIN","USER")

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
//    @Bean
//    public CommandLineRunner initAdmin(UserRepository userRepo, PasswordEncoder passwordEncoder) {
//        return args -> {
//            String adminEmail = "manish@gmail.com";
//            if (userRepo.findByUserEmail(adminEmail)) {
//                User admin = new User();
//                admin.setUserEmail(adminEmail);
//                admin.setPassword(passwordEncoder.encode("manish@123"));
//                admin.setRole(Role.ADMIN);
//
//                userRepo.save(admin);
//                System.out.println(">>> DEFAULT ADMIN CREATED <<<");
//            }
//        };
//    }
}
