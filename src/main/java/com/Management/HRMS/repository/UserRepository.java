package com.Management.HRMS.repository;

import com.Management.HRMS.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
   User findByUserEmail(String email);
}
