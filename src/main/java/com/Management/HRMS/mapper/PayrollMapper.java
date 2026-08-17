package com.Management.HRMS.mapper;

import com.Management.HRMS.dto.PayrollResponse;
import com.Management.HRMS.entity.Payroll;
import com.Management.HRMS.enums.PayrollStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PayrollMapper {

    public PayrollResponse toResponse(Payroll payroll){
        PayrollResponse response = new PayrollResponse();
        response.setId(payroll.getId());
        response.setEmployeeName(payroll.getEmployee().getEmpName());
        response.setMonth(payroll.getMonth());
        response.setYear(payroll.getYear());
        response.setStatus(payroll.getStatus());
        response.setBasicSalary(payroll.getBasicSalary());
        response.setAllowances(payroll.getAllowances());
        response.setTax(payroll.getTax());
        response.setDeductions(payroll.getDeductions());
        response.setNetSalary(payroll.getNetSalary());
        response.setGeneratedAt(payroll.getGeneratedAt());
        return response;
    }
}
