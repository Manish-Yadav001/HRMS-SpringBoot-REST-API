package com.Management.HRMS.serviceImpl;

import com.Management.HRMS.dto.DepartmentRequest;
import com.Management.HRMS.dto.DepartmentResponse;
import com.Management.HRMS.entity.Department;
import com.Management.HRMS.entity.Employee;
import com.Management.HRMS.exceptions.GlobalException;
import com.Management.HRMS.mapper.DepartmentMapper;
import com.Management.HRMS.repository.DepartmentRepository;
import com.Management.HRMS.repository.EmployeeRepository;
import com.Management.HRMS.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
private final EmployeeRepository employeeRepository;
    public DepartmentServiceImpl(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper,EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
        this.employeeRepository=employeeRepository;
    }

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest departmentRequest) {
        Optional<Department> existDep = departmentRepository.findByDepName(departmentRequest.getDepName());
        if (existDep.isPresent()) {
            throw new GlobalException.DuplicateResourceException(
                    "Department already exists with this name: " + departmentRequest.getDepName());
        }
        Department department = departmentMapper.toEntity(departmentRequest);
        Department savedDepartment = departmentRepository.save(department);
        return departmentMapper.toResponse(savedDepartment);
    }

    @Override
    public List<DepartmentResponse> getAllDepartment() {
        List<Department> departments = departmentRepository.findAll();

        return departments.stream()
                .map(departmentMapper::toResponse)
                .toList();
    }

    @Override
    public DepartmentResponse getDepartmentById(Long id) {
        Optional<Department> existdep = departmentRepository.findById(id);
        if (existdep.isEmpty()) {
            throw new GlobalException.ResourceNotFoundException(
                    "Department doesn't exist with this id"
                            + id);
        }
        return departmentMapper.toResponse(existdep.get());
    }

    @Override
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest departmentRequest) {
        Department department = departmentRepository.findById(id).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException("Department doesn't exist with this id : )" + id));

        department.setDepName(departmentRequest.getDepName());
        department.setDescription(departmentRequest.getDescription());

        Department updateDepartment = departmentRepository.save(department);
        return departmentMapper.toResponse(updateDepartment);
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException("Department doesn't exist with this id : )" + id));

        List<Employee> employees = employeeRepository.findByDepartment_DepId(id);
        if (!employees.isEmpty()) {
            throw new GlobalException.BadRequestException(
                    "Cannot delete department with active employees. Reassign or remove employees first.");
        }
        departmentRepository.delete(department);
    }

}
