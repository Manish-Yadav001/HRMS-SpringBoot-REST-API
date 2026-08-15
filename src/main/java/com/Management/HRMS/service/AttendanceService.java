package com.Management.HRMS.service;

import com.Management.HRMS.dto.AttendenceResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface AttendanceService {
    AttendenceResponse checkIn(Long employeeId);
    AttendenceResponse checkOut(Long employeeId);
    List<AttendenceResponse> getMonthlyAttendance(Long employeeId, int month, int year);
}
