package com.Management.HRMS.service;

import com.Management.HRMS.dto.PayrollResponse;

import java.util.List;

public interface PayrollService {
    PayrollResponse generatePayroll(Long employeeId, Integer month, Integer year);
    PayrollResponse getPayslip(Long employeeId, Integer month, Integer year);
    List<PayrollResponse> getPayrollHistory(Long employeeId);
}
