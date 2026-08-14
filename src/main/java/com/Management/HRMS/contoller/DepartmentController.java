package com.Management.HRMS.contoller;

import com.Management.HRMS.dto.DepartmentRequest;
import com.Management.HRMS.dto.DepartmentResponse;
import com.Management.HRMS.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/createDepartment")
    public ResponseEntity<DepartmentResponse> createDepartment(
            @RequestBody DepartmentRequest departmentRequest){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(departmentService.createDepartment(departmentRequest));
    }

    @GetMapping("/getAllDepartment")
    public ResponseEntity<List<DepartmentResponse>> getAllDepartment(){
        return ResponseEntity.ok(departmentService.getAllDepartment());
    }

    @GetMapping("/getDepartmentById/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long id){
        return ResponseEntity
                .ok(departmentService.getDepartmentById(id));
    }
    @PutMapping("updateDepartment/{id}")
    public ResponseEntity<DepartmentResponse> updateDepartment(
            @PathVariable Long id , @RequestBody DepartmentRequest departmentRequest){
        return ResponseEntity
                .ok(departmentService.updateDepartment(id, departmentRequest));
    }
    @DeleteMapping("/deleteDepartment/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
