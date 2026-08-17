package com.Management.HRMS.repository;

import com.Management.HRMS.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface PayrollRepository extends JpaRepository<Payroll,Integer> {
    Optional<Payroll> findByEmployee_EmpIdAndMonthAndYear(Long empId, Integer month, Integer year);
    List<Payroll> findByEmployee_EmpId(Long empId);
}
