package com.Management.HRMS.mapper;

import com.Management.HRMS.dto.DepartmentRequest;
import com.Management.HRMS.dto.DepartmentResponse;
import com.Management.HRMS.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    public Department toEntity(DepartmentRequest request){
        Department department=new Department();
        department.setDepName(request.getDepName());
        department.setDescription(request.getDescription());
        return department;
    }

    public DepartmentResponse toResponse(Department department){
        DepartmentResponse response=new DepartmentResponse();
        response.setDepId(department.getDepId());
        response.setDepName(department.getDepName());
        response.setDescription(department.getDescription());
        return response;
    }
}
