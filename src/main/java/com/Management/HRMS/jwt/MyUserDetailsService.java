package com.Management.HRMS.jwt;

import com.Management.HRMS.entity.User;
import com.Management.HRMS.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private UserRepository userRepo;

    public MyUserDetailsService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
       User user=userRepo.findByUserEmail(email);
       if(user==null){
           System.out.println("USER NOT FOUND");
           throw new UsernameNotFoundException("USER NOT FOUND");
       }
       return new UserPrincipal(user);
    }
}
