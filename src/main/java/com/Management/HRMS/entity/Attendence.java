//package com.Management.HRMS.entity;
//
//import com.Management.HRMS.enums.AttendanceStatus;
//import jakarta.persistence.*;
//import org.hibernate.annotations.CreationTimestamp;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//
//@Entity
//public class Attendence {
//    @Id
//    private int atdId;
//    private LocalDate date;
//    @CreationTimestamp
//    private LocalTime inTime;
//    @CreationTimestamp
//    private LocalTime outTime;
//    private int workHr;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private AttendanceStatus status;
//
//    @ManyToOne
//    @JoinColumn(name = "employee_id", nullable = false)
//    private Employee employee;
//
//    public int getAtdId() {
//        return atdId;
//    }
//
//    public void setAtdId(int atdId) {
//        this.atdId = atdId;
//    }
//
//    public LocalDate getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDate date) {
//        this.date = date;
//    }
//
//    public LocalTime getInTime() {
//        return inTime;
//    }
//
//    public void setInTime(LocalTime inTime) {
//        this.inTime = inTime;
//    }
//
//    public LocalTime getOutTime() {
//        return outTime;
//    }
//
//    public void setOutTime(LocalTime outTime) {
//        this.outTime = outTime;
//    }
//
//    public int getWorkHr() {
//        return workHr;
//    }
//
//    public void setWorkHr(int workHr) {
//        this.workHr = workHr;
//    }
//
//    public AttendanceStatus getStatus() {
//        return status;
//    }
//
//    public void setStatus(AttendanceStatus status) {
//        this.status = status;
//    }
//
//    public Employee getEmployee() {
//        return employee;
//    }
//
//    public void setEmployee(Employee employee) {
//        this.employee = employee;
//    }
//}
