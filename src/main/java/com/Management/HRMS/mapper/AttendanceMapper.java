package com.Management.HRMS.mapper;

import com.Management.HRMS.dto.AttendenceResponse;
import com.Management.HRMS.entity.Attendance;
import org.springframework.stereotype.Component;

@Component
public class AttendanceMapper {
    public AttendenceResponse toResponse(Attendance attendance) {
        AttendenceResponse response = new AttendenceResponse();
        response.setAttendanceId(attendance.getAtdId());
        response.setAttendanceDate(attendance.getDate());
        response.setCheckInTime(attendance.getInTime());
        response.setCheckOutTime(attendance.getOutTime());
        response.setWorkingHours(attendance.getWorkHr());
        response.setStatus(attendance.getStatus());
        response.setEmployeeName(attendance.getEmployee().getEmpName());
        return response;
    }
}
