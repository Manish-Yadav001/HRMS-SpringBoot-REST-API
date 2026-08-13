package com.Management.HRMS.contoller;

import com.Management.HRMS.dto.EmployeeRequest;
import com.Management.HRMS.dto.EmployeeResponse;
import com.Management.HRMS.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(
            EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    @PostMapping("/createEmployee")
    public ResponseEntity<EmployeeResponse> createEmployee(
            @RequestBody EmployeeRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        employeeService.createEmployee(request)
                );
    }

    @GetMapping("/getAllEmployee")
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployee()
        );
    }

    @GetMapping("/getEmpById/{id}")
    public ResponseEntity<EmployeeResponse> getById(
            @PathVariable int id) {

        return ResponseEntity.ok(
                employeeService.getById(id)
        );
    }


    @PutMapping("updateEmployee/{id}")
    public ResponseEntity<EmployeeResponse>
    updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeRequest request) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(
                        id,
                        request
                )
        );
    }


    @DeleteMapping("employeeTerminate/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable int id) {

        employeeService.terminateEmp(id);

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/EmpBydepartment/{departmentId}")
    public ResponseEntity<List<EmployeeResponse>>
    getEmployeesByDepartment(
            @PathVariable int departmentId) {

        return ResponseEntity.ok(
                employeeService
                        .getEmpByDepartment(
                                departmentId
                        )
        );
    }
}
