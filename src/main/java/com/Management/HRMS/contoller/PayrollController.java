package com.Management.HRMS.contoller;

import com.Management.HRMS.dto.PayrollResponse;
import com.Management.HRMS.service.PayrollService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PayrollController {
    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    @PostMapping("/payroll/generate/{employeeId}")
    public ResponseEntity<PayrollResponse> generatePayroll(
            @PathVariable Long employeeId,
            @RequestParam Integer month,
            @RequestParam Integer year) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(payrollService.generatePayroll(employeeId, month, year));
    }
    @GetMapping("/payroll/payslip/{employeeId}")
    public ResponseEntity<PayrollResponse> getPayslip(
            @PathVariable Long employeeId,
            @RequestParam Integer month,
            @RequestParam Integer year) {
        return ResponseEntity.ok(payrollService.getPayslip(employeeId, month, year));
    }
    @GetMapping("/payroll/history/{employeeId}")
    public ResponseEntity<List<PayrollResponse>> getPayrollHistory(
            @PathVariable Long employeeId
    ){
        return ResponseEntity.ok(payrollService.getPayrollHistory(employeeId));
    }
}
