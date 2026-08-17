package com.Management.HRMS.serviceImpl;

import com.Management.HRMS.dto.PayrollResponse;
import com.Management.HRMS.entity.Employee;
import com.Management.HRMS.entity.Payroll;
import com.Management.HRMS.enums.PayrollStatus;
import com.Management.HRMS.exceptions.GlobalException;
import com.Management.HRMS.mapper.PayrollMapper;
import com.Management.HRMS.repository.EmployeeRepository;
import com.Management.HRMS.repository.PayrollRepository;
import com.Management.HRMS.service.PayrollService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PayrollServiceImpl implements PayrollService {
    private final EmployeeRepository employeeRepository;
    private final PayrollMapper payrollMapper;
    private final PayrollRepository payrollRepository;

    public PayrollServiceImpl(EmployeeRepository employeeRepository
            , PayrollMapper payrollMapper, PayrollRepository payrollRepository) {
        this.employeeRepository = employeeRepository;
        this.payrollMapper = payrollMapper;
        this.payrollRepository = payrollRepository;
    }

    @Override
    public PayrollResponse generatePayroll(Long employeeId, Integer month, Integer year) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new GlobalException.ResourceNotFoundException(
                                "Employee doesn't exist with this ID :" + employeeId
                        ));
        Optional<Payroll> existPayroll = payrollRepository
                .findByEmployee_EmpIdAndMonthAndYear(employeeId, month, year);
        if (existPayroll.isPresent()) {
            throw new GlobalException.DuplicateResourceException(
                    "Payroll already generated for this month and year");
        }
        BigDecimal basicSalary = BigDecimal.valueOf(employee.getSalary());
        BigDecimal allowances = basicSalary.multiply(BigDecimal.valueOf(0.20));
        BigDecimal tax = basicSalary.multiply(BigDecimal.valueOf(0.10));
        BigDecimal deductions = BigDecimal.ZERO;
        BigDecimal netSalary = basicSalary.add(allowances).subtract(deductions).subtract(tax);
        Payroll payroll = new Payroll();
        payroll.setEmployee(employee);
        payroll.setMonth(month);
        payroll.setYear(year);
        payroll.setBasicSalary(basicSalary);
        payroll.setAllowances(allowances);
        payroll.setDeductions(deductions);
        payroll.setTax(tax);
        payroll.setNetSalary(netSalary);
        payroll.setStatus(PayrollStatus.PENDING);

        Payroll savedPayroll = payrollRepository.save(payroll);
        return payrollMapper.toResponse(savedPayroll);
    }

    @Override
    public PayrollResponse getPayslip(Long employeeId, Integer month, Integer year) {
        Optional<Payroll> existPayroll=payrollRepository
                .findByEmployee_EmpIdAndMonthAndYear(employeeId,month,year);
        if(existPayroll.isEmpty()){
            throw new GlobalException
                    .ResourceNotFoundException("Payslip not found for this month");
        }
        return payrollMapper.toResponse(existPayroll.get());
    }

    @Override
    public List<PayrollResponse> getPayrollHistory(Long employeeId) {
        List<Payroll> payrolls = payrollRepository.findByEmployee_EmpId(employeeId);
        return payrolls.stream()
                .map(payrollMapper::toResponse)
                .toList();
    }
}
