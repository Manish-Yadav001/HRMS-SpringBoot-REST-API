package com.Management.HRMS.service;

import com.Management.HRMS.dto.EmployeeRequest;
import com.Management.HRMS.dto.EmployeeResponse;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeRequest request);
    List<EmployeeResponse> getAllEmployee();
    EmployeeResponse getById(Long id);
    void terminateEmp(Long id);
    List<EmployeeResponse> getEmpByDepartment(Long depId);
    EmployeeResponse updateEmployee(Long id,EmployeeRequest request);
}
