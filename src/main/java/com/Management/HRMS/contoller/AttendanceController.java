package com.Management.HRMS.contoller;

import com.Management.HRMS.dto.AttendenceResponse;
import com.Management.HRMS.service.AttendanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/checkIn/{employeeId}")
    public ResponseEntity<AttendenceResponse> checkIn(@PathVariable Long employeeId) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(attendanceService.checkIn(employeeId));
    }

    @PostMapping("/checkOut/{employeeId}")
    public ResponseEntity<AttendenceResponse> checkOut(@PathVariable Long employeeId) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(attendanceService.checkOut(employeeId));
    }

    @GetMapping("/monthlyAttendance/{employeeId}")
    public ResponseEntity<List<AttendenceResponse>> getMonthlyAttendance(
            @PathVariable Long employeeId,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity
                .ok(attendanceService.getMonthlyAttendance(employeeId, month, year));
    }
}
