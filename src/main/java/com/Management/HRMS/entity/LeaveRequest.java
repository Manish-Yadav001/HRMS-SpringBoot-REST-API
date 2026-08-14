//package com.Management.HRMS.entity;
//
//import com.Management.HRMS.enums.LeaveStatus;
//import com.Management.HRMS.enums.LeaveType;
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//import lombok.NoArgsConstructor;
//import lombok.AllArgsConstructor;
//import org.hibernate.annotations.CreationTimestamp;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "leave_requests")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class LeaveRequest {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "employee_id", nullable = false)
//    private Employee employee;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private LeaveType leaveType;
//
//    @Column(nullable = false)
//    private LocalDate startDate;
//
//    private LocalDate endDate;
//
//    private String reason;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private LeaveStatus status = LeaveStatus.PENDING;
//
//    @ManyToOne
//    @JoinColumn(name = "approved_by")
//    private Employee approvedBy;
//
//    private LocalDateTime approvedAt;
//
//    private String rejectionReason;
//
//    @CreationTimestamp
//    @Column(updatable = false)
//    private LocalDateTime appliedOn;
//}
