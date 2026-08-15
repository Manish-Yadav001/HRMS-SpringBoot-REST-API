package com.Management.HRMS.serviceImpl;

import com.Management.HRMS.dto.AttendenceResponse;
import com.Management.HRMS.entity.Attendance;
import com.Management.HRMS.entity.Employee;
import com.Management.HRMS.enums.AttendanceStatus;
import com.Management.HRMS.exceptions.GlobalException;
import com.Management.HRMS.mapper.AttendanceMapper;
import com.Management.HRMS.repository.AttendanceRepository;
import com.Management.HRMS.repository.EmployeeRepository;
import com.Management.HRMS.service.AttendanceService;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
@Service
public class AttendanceServiceImpl implements AttendanceService {
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    private final AttendanceMapper attendanceMapper;

    public AttendanceServiceImpl(EmployeeRepository employeeRepository,
                                 AttendanceRepository attendanceRepository,
                                 AttendanceMapper attendanceMapper) {
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
        this.attendanceMapper = attendanceMapper;
    }

    @Override
    public AttendenceResponse checkIn(Long employeeId) {
        Optional<Employee> existEmp=employeeRepository.findById(employeeId);
        if(existEmp.isEmpty()){
            throw new GlobalException.
                    ResourceNotFoundException(
                            "Employee doesn't Exist with this id: "
                                    +employeeId);
        }
        Optional<Attendance> existAttendance=attendanceRepository.
                findByEmployee_EmpIdAndDate(employeeId, LocalDate.now());
        if(existAttendance.isPresent()){
            throw new GlobalException.
                    DuplicateResourceException(
                            "Employee Attendance already exist");
        }
        Attendance attendance=new Attendance();
        attendance.setEmployee(existEmp.get());
        attendance.setDate(LocalDate.now());
        attendance.setInTime(LocalTime.now());
        attendance.setStatus(AttendanceStatus.PRESENT);
       Attendance savedAtttendance= attendanceRepository.save(attendance);
        return attendanceMapper.toResponse(savedAtttendance);
    }

    @Override
    public AttendenceResponse checkOut(Long employeeId) {
        Optional<Attendance> existAttendance=attendanceRepository.findByEmployee_EmpIdAndDate(employeeId,LocalDate.now());
        if(existAttendance.isEmpty()){
            throw new GlobalException.
                    BadRequestException(
                            "No check-in found for today. Please check in first.");
        }
        Attendance attendance = existAttendance.get();
        if (attendance.getOutTime() != null) {
            throw new GlobalException.BadRequestException(
                    "Already checked out for today.");
        }

        attendance.setOutTime(LocalTime.now());
        Duration duration = Duration.between(attendance.getInTime(), attendance.getOutTime());
        double hours = duration.toMinutes() / 60.0;
        attendance.setWorkHr(hours);

        Attendance savedAttendance = attendanceRepository.save(attendance);
        return attendanceMapper.toResponse(savedAttendance);
    }

    @Override
    public List<AttendenceResponse> getMonthlyAttendance(Long employeeId, int month, int year) {
        Optional<Employee> existEmployee=employeeRepository.findById(employeeId);
        if(existEmployee.isEmpty()){
            throw new GlobalException.
                    ResourceNotFoundException("Employee doesn't exist with this ID: "
                    +employeeId);
        }
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        List<Attendance> attendanceList= attendanceRepository.findByEmployee_EmpIdAndDateBetween(employeeId,startDate,endDate);

        return attendanceList.
                stream()
                .map(attendanceMapper::toResponse)
                .toList();
    }
}
