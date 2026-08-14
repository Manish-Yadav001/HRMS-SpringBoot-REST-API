package com.Management.HRMS.service;

import com.Management.HRMS.dto.DepartmentRequest;
import com.Management.HRMS.dto.DepartmentResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface DepartmentService {
    DepartmentResponse createDepartment(DepartmentRequest departmentRequest);

    List<DepartmentResponse> getAllDepartment();

    DepartmentResponse getDepartmentById(Long id);

    DepartmentResponse updateDepartment(Long id, DepartmentRequest departmentRequest);

    void deleteDepartment(Long id);
}
