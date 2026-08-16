package com.Management.HRMS.serviceImpl;

import com.Management.HRMS.dto.LeaveApplyRequest;
import com.Management.HRMS.dto.LeaveResponse;
import com.Management.HRMS.entity.Employee;
import com.Management.HRMS.entity.LeaveBalance;
import com.Management.HRMS.entity.LeaveRequest;
import com.Management.HRMS.enums.LeaveStatus;
import com.Management.HRMS.enums.LeaveType;
import com.Management.HRMS.exceptions.GlobalException;
import com.Management.HRMS.mapper.LeaveMapper;
import com.Management.HRMS.repository.EmployeeRepository;
import com.Management.HRMS.repository.LeaveBalanceRepository;
import com.Management.HRMS.repository.LeaveRequestRepository;
import com.Management.HRMS.service.LeaveService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
@Service
public class LeaveServiceImpl implements LeaveService {
    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveBalanceRepository leaveBalanceRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveMapper leaveMapper;

    public LeaveServiceImpl(LeaveRequestRepository leaveRequestRepository
            , LeaveBalanceRepository leaveBalanceRepository
            , EmployeeRepository employeeRepository, LeaveMapper leaveMapper) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.employeeRepository = employeeRepository;
        this.leaveMapper = leaveMapper;
    }

    @Override
    public LeaveResponse applyLeave(Long employeeId, LeaveApplyRequest request) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() ->
                new GlobalException
                        .ResourceNotFoundException(
                        "Employee doesn't exist with this ID : "
                                + employeeId));

        int currentYear = LocalDate.now().getYear();
        LeaveBalance leaveBalance = leaveBalanceRepository.findByEmployee_EmpIdAndYear(employeeId, currentYear)
                .orElseThrow(() -> new GlobalException.ResourceNotFoundException(
                        "Leave balance not found for this year. Contact HR."
                ));
        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;
        if (request.getLeaveType() == LeaveType.CASUAL && leaveBalance.getCasualLeave() < days) {
            throw new GlobalException.BadRequestException("Insufficient casual leave balance");
        }
        if (request.getLeaveType() == LeaveType.SICK && leaveBalance.getSickLeave() < days) {
            throw new GlobalException.BadRequestException("Insufficient sick leave balance");
        }
        if (request.getLeaveType() == LeaveType.PAID && leaveBalance.getPaidLeave() < days) {
            throw new GlobalException.BadRequestException("Insufficient paid leave balance");
        }
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employee);
        leaveRequest.setLeaveType(request.getLeaveType());
        leaveRequest.setStartDate(request.getStartDate());
        leaveRequest.setEndDate(request.getEndDate());
        leaveRequest.setReason(request.getReason());
        leaveRequest.setStatus(LeaveStatus.PENDING);
        LeaveRequest savedLeave = leaveRequestRepository.save(leaveRequest);
        return leaveMapper.toResponse(savedLeave);
    }

    @Override
    public LeaveResponse managerApprove(Long leaveId, Long managerId) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveId).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException(
                        "Leave request not found with id: " + leaveId
                ));
        if (leaveRequest.getStatus() != LeaveStatus.PENDING) {
            throw new GlobalException.BadRequestException(
                    "Leave request is not in pending state");
        }
        Employee manager = employeeRepository.findById(managerId)
                .orElseThrow(() ->
                        new GlobalException
                                .ResourceNotFoundException("Manager not found with this id: "
                                + managerId));
        if (leaveRequest.getEmployee().getManager() == null) {
            throw new GlobalException.BadRequestException(
                    "This employee has no assigned manager");
        }

        if (!leaveRequest.getEmployee().getManager().getEmpId().equals(managerId)) {
            throw new GlobalException.BadRequestException(
                    "You are not authorized to approve this employee's leave");
        }
        leaveRequest.setStatus(LeaveStatus.MANAGER_APPROVED);
        leaveRequest.setApprovedBy(manager);
        leaveRequest.setApprovedAt(LocalDateTime.now());
        LeaveRequest approvedLeave = leaveRequestRepository.save(leaveRequest);
        return leaveMapper.toResponse(approvedLeave);
    }

    @Override
    public LeaveResponse hrApprove(Long leaveId, Long hrId) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveId).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException(
                        "Leave request not found with id: " + leaveId
                ));
        if (leaveRequest.getStatus() != LeaveStatus.MANAGER_APPROVED) {
            throw new GlobalException.BadRequestException(
                    "Leave request is not Approved by Manager");
        }
        Employee hr = employeeRepository.findById(hrId)
                .orElseThrow(() ->
                        new GlobalException
                                .ResourceNotFoundException(
                                "HR not found with this ID : "
                                        + hrId));
        int currentYear=LocalDate.now().getYear();
        LeaveBalance leaveBalance = leaveBalanceRepository
                .findByEmployee_EmpIdAndYear(leaveRequest.getEmployee().getEmpId(), currentYear)
                .orElseThrow(() -> new GlobalException.ResourceNotFoundException(
                        "Leave balance not found for this employee"));
        long days = ChronoUnit.DAYS.between(leaveRequest.getStartDate(), leaveRequest.getEndDate()) + 1;

        if (leaveRequest.getLeaveType() == LeaveType.CASUAL) {
            leaveBalance.setCasualLeave(leaveBalance.getCasualLeave() - (int) days);
        } else if (leaveRequest.getLeaveType() == LeaveType.SICK) {
            leaveBalance.setSickLeave(leaveBalance.getSickLeave() - (int) days);
        } else if (leaveRequest.getLeaveType() == LeaveType.PAID) {
            leaveBalance.setPaidLeave(leaveBalance.getPaidLeave() - (int) days);
        }

        leaveBalanceRepository.save(leaveBalance);
        leaveRequest.setStatus(LeaveStatus.HR_APPROVED);
        leaveRequest.setApprovedBy(hr);
        leaveRequest.setApprovedAt(LocalDateTime.now());
       LeaveRequest hrApproved= leaveRequestRepository.save(leaveRequest);
        return leaveMapper.toResponse(hrApproved);
    }

    @Override
    public LeaveResponse rejectLeave(Long leaveId, String rejectionReason) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveId).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException(
                        "Leave request not found with id: " + leaveId
                ));
        if (leaveRequest.getStatus() != LeaveStatus.MANAGER_APPROVED&&leaveRequest.getStatus() != LeaveStatus.PENDING) {
            throw new GlobalException.BadRequestException(
                    "Leave request is not Approved by Manager or Leave request is not in pending state");
        }
        leaveRequest.setStatus(LeaveStatus.REJECTED);
        leaveRequest.setRejectionReason(rejectionReason);
        LeaveRequest rejectLeave=leaveRequestRepository.save(leaveRequest);
        return leaveMapper.toResponse(rejectLeave);
    }

    @Override
    public List<LeaveResponse> getLeaveHistory(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() ->
                new GlobalException.ResourceNotFoundException(
                        "Employee not found with this id: " + employeeId
                ));
      List<LeaveRequest>employees=  leaveRequestRepository.findByEmployee_EmpId(employeeId);
        return employees.stream()
                .map(leaveMapper::toResponse)
                .toList();
    }

    @Override
    public List<LeaveResponse> getPendingApprovalsForManager(Long managerId) {
        Employee manager = employeeRepository.findById(managerId)
            .orElseThrow(() ->
                    new GlobalException.ResourceNotFoundException(
                            "Manager not found with this id: " + managerId));

        List<LeaveRequest> pendingLeaves = leaveRequestRepository
                .findByStatusAndEmployee_Manager_EmpId(LeaveStatus.PENDING, managerId);

        return pendingLeaves.stream()
                .map(leaveMapper::toResponse)
                .toList();
    }
}
