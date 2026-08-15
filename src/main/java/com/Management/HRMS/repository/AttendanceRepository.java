package com.Management.HRMS.repository;

import com.Management.HRMS.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long> {
    Optional<Attendance> findByEmployee_EmpIdAndDate(Long empId, LocalDate date);
    List<Attendance> findByEmployee_EmpIdAndDateBetween(Long empId, LocalDate start, LocalDate end);
}
