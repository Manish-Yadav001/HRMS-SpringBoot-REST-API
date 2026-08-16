package com.Management.HRMS.service;

import com.Management.HRMS.dto.LeaveApplyRequest;
import com.Management.HRMS.dto.LeaveResponse;

import java.util.List;

public interface LeaveService {
    LeaveResponse applyLeave(Long employeeId, LeaveApplyRequest request);
    LeaveResponse managerApprove(Long leaveId, Long managerId);
    LeaveResponse hrApprove(Long leaveId, Long hrId);
    LeaveResponse rejectLeave(Long leaveId, String rejectionReason);
    List<LeaveResponse> getLeaveHistory(Long employeeId);
    List<LeaveResponse> getPendingApprovalsForManager(Long managerId);
}
