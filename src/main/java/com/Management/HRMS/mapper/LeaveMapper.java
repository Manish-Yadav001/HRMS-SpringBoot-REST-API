package com.Management.HRMS.mapper;

import com.Management.HRMS.dto.LeaveResponse;
import com.Management.HRMS.entity.LeaveRequest;
import org.springframework.stereotype.Component;

@Component
public class LeaveMapper {
    public LeaveResponse toResponse(LeaveRequest leaveRequest) {
        LeaveResponse response = new LeaveResponse();
        response.setId(leaveRequest.getId());
        response.setEmployeeName(leaveRequest.getEmployee().getEmpName());
        response.setLeaveType(leaveRequest.getLeaveType());
        response.setStartDate(leaveRequest.getStartDate());
        response.setEndDate(leaveRequest.getEndDate());
        response.setReason(leaveRequest.getReason());
        response.setStatus(leaveRequest.getStatus());
        response.setRejectionReason(leaveRequest.getRejectionReason());
        response.setAppliedOn(leaveRequest.getAppliedOn());
        if (leaveRequest.getApprovedBy() != null) {
            response.setApprovedByName(leaveRequest.getApprovedBy().getEmpName());
        }

        return response;
    }
}
