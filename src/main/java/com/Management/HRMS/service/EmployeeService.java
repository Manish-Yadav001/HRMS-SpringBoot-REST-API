package com.Management.HRMS.service;

import com.Management.HRMS.dto.EmployeeRequest;
import com.Management.HRMS.dto.EmployeeResponse;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeRequest request);
    List<EmployeeResponse> getAllEmployee();
    EmployeeResponse getById(int id);
    void terminateEmp(int id);
    List<EmployeeResponse> getEmpByDepartment(int depId);
    EmployeeResponse updateEmployee(int id,EmployeeRequest request);
}
