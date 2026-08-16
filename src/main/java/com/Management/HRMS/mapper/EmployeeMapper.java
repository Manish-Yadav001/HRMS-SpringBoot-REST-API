package com.Management.HRMS.mapper;

import com.Management.HRMS.dto.EmployeeRequest;
import com.Management.HRMS.dto.EmployeeResponse;
import com.Management.HRMS.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequest request) {
        Employee employee = new Employee();
        employee.setEmail(request.getEmail());
        employee.setEmpName(request.getEmpName());
        employee.setPhoneNo(request.getPhoneNo());
        employee.setDOB(request.getDOB());
        employee.setGender(request.getGender());
        employee.setJoinDate(request.getJoinDate());
        employee.setSalary(request.getSalary());
        employee.setAddress(request.getAddress());
        return employee;
    }
    public EmployeeResponse toResponse(Employee employee){
        EmployeeResponse response=new EmployeeResponse();
        if (employee.getManager() != null) {
            response.setManagerName(employee.getManager().getEmpName());
        }
        response.setEmpId(employee.getEmpId());
        response.setEmail(employee.getEmail());
        response.setEmpName(employee.getEmpName());
        response.setPhoneNo(employee.getPhoneNo());
        response.setDOB(employee.getDOB());
        response.setGender(employee.getGender());
        response.setJoinDate(employee.getJoinDate());
        response.setSalary(employee.getSalary());
        response.setAddress(employee.getAddress());
        response.setStatus(employee.getStatus());
        return response;
    }
}
