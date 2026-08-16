package com.Management.HRMS.contoller;

import com.Management.HRMS.dto.LeaveApplyRequest;
import com.Management.HRMS.dto.LeaveResponse;
import com.Management.HRMS.dto.RejectRequest;
import com.Management.HRMS.service.LeaveService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LeaveController {
    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }
    @PostMapping("applyLeave/{employeeId}")
    public ResponseEntity<LeaveResponse> applyLeave(
            @PathVariable Long employeeId,
            @RequestBody LeaveApplyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(leaveService.applyLeave(employeeId, request));
    }
    @PutMapping("/leaves/{leaveId}/managerApprove/{managerId}")
    public ResponseEntity<LeaveResponse> managerApprove(
            @PathVariable Long leaveId,
            @PathVariable Long managerId) {
        return ResponseEntity.ok(leaveService.managerApprove(leaveId, managerId));
    }
    @PutMapping("/rejectLeave/{leaveId}")
    public ResponseEntity<LeaveResponse> rejectLeave(
            @PathVariable Long leaveId,
            @RequestBody RejectRequest request) {
        return ResponseEntity.ok(leaveService.rejectLeave(leaveId, request.getRejectionReason()));
    }
    @PutMapping("/leaves/{leaveId}/hrApprove/{hrId}")
    public ResponseEntity<LeaveResponse> hrApprove(
            @PathVariable Long leaveId,
            @PathVariable Long hrId) {
        return ResponseEntity.ok(leaveService.hrApprove(leaveId, hrId));
    }

    @GetMapping("/leaveHistory/{employeeId}")
    public ResponseEntity<List<LeaveResponse>> getLeaveHistory(@PathVariable Long employeeId) {
        return ResponseEntity.ok(leaveService.getLeaveHistory(employeeId));
    }

    @GetMapping("/pendingApprovals/{managerId}")
    public ResponseEntity<List<LeaveResponse>> getPendingApprovals(@PathVariable Long managerId) {
        return ResponseEntity.ok(leaveService.getPendingApprovalsForManager(managerId));
    }
}
