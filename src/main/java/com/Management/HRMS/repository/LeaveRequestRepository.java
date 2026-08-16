package com.Management.HRMS.repository;

import com.Management.HRMS.entity.LeaveRequest;
import com.Management.HRMS.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployee_EmpId(Long empId);
    List<LeaveRequest> findByStatusAndEmployee_Manager_EmpId(LeaveStatus status, Long managerId);
    List<LeaveRequest> findByStatus(LeaveStatus status); ;

}
