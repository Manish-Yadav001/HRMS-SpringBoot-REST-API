package com.Management.HRMS.repository;

import com.Management.HRMS.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface DepartmentRepository extends JpaRepository<Department,Integer> {
    Optional<Department> findByDepName(String name);
    Optional<Department> findByDepId(int id);
}
