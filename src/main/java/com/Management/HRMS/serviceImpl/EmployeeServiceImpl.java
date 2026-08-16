package com.Management.HRMS.serviceImpl;

import com.Management.HRMS.dto.EmployeeRequest;
import com.Management.HRMS.dto.EmployeeResponse;
import com.Management.HRMS.entity.Department;
import com.Management.HRMS.entity.Employee;
import com.Management.HRMS.entity.LeaveBalance;
import com.Management.HRMS.enums.EmployeeStatus;
import com.Management.HRMS.exceptions.GlobalException;
import com.Management.HRMS.mapper.EmployeeMapper;
import com.Management.HRMS.repository.DepartmentRepository;
import com.Management.HRMS.repository.EmployeeRepository;
import com.Management.HRMS.repository.LeaveBalanceRepository;
import com.Management.HRMS.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;
private final LeaveBalanceRepository leaveBalanceRepository;
    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository, DepartmentRepository departmentRepository,
            EmployeeMapper employeeMapper,LeaveBalanceRepository leaveBalanceRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.employeeMapper = employeeMapper;
        this.leaveBalanceRepository = leaveBalanceRepository;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Optional<Employee> empExist = employeeRepository.findByEmail(request.getEmail());
        if (empExist.isPresent()) {
            throw new GlobalException.DuplicateResourceException(
                    "Employee with email already exists: "
                            + request.getEmail());
        }
        Department department =
                departmentRepository.findById(request.getDepartmentId())
                        .orElseThrow(() ->
                                new GlobalException.ResourceNotFoundException(
                                        "Department not found with id: "
                                                + request.getDepartmentId()
                                ));

        Employee employee = employeeMapper.toEntity(request);

        if (request.getManagerId() != null) {
            Employee manager = employeeRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new GlobalException.ResourceNotFoundException(
                            "Manager not found with id: " + request.getManagerId()));
            employee.setManager(manager);
        }
        employee.setDepartment(department);
        employee.setStatus(EmployeeStatus.ACTIVE);
        Employee savedEmployee = employeeRepository.save(employee);
        LeaveBalance leaveBalance = new LeaveBalance();
        leaveBalance.setEmployee(savedEmployee);
        leaveBalance.setYear(LocalDate.now().getYear());
        leaveBalance.setCasualLeave(12);
        leaveBalance.setSickLeave(10);
        leaveBalance.setPaidLeave(15);
        leaveBalanceRepository.save(leaveBalance);
        return employeeMapper.toResponse(savedEmployee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getById(Long id) {
        Optional<Employee> empExist = employeeRepository.findById(id);
        if (empExist.isEmpty()) {
            throw new GlobalException.ResourceNotFoundException(
                    "Employee not found with this id: "
                            + id
            );
        }
        return employeeMapper.toResponse(empExist.get());
    }

    @Override
    public void terminateEmp(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException(
                        "Employee not found with this id: "
                                + id
                ));
        employee.setStatus(EmployeeStatus.TERMINATED);
        employeeRepository.save(employee);
    }

    @Override
    public List<EmployeeResponse> getEmpByDepartment(Long depId) {
        departmentRepository.findById(depId).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException(
                        "Department not found with this id: "
                                + depId
                ));
        List<Employee> employees = employeeRepository.findByDepartment_DepId(depId);
        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new GlobalException.ResourceNotFoundException(
                                        "Employee not found with id: "
                                                + id
                                )
                        );
        if (request.getManagerId() != null) {
            Employee manager = employeeRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new GlobalException.ResourceNotFoundException(
                            "Manager not found with id: " + request.getManagerId()));
            employee.setManager(manager);
        }
        employee.setEmail(request.getEmail());
        employee.setEmpName(request.getEmpName());
        employee.setPhoneNo(request.getPhoneNo());
        employee.setDOB(request.getDOB());
        employee.setGender(request.getGender());
        employee.setJoinDate(request.getJoinDate());
        employee.setSalary(request.getSalary());
        employee.setAddress(request.getAddress());

        Department department =
                departmentRepository.findById(
                        request.getDepartmentId()
                ).orElseThrow(() ->
                        new GlobalException.ResourceNotFoundException(
                                "Department not found with id: "
                                        + request.getDepartmentId()
                        )
                );

        employee.setDepartment(department);
        Employee updatedEmployee =
                employeeRepository.save(employee);

        return employeeMapper.toResponse(updatedEmployee);
    }


}
