//package com.Management.HRMS.entity;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//import lombok.NoArgsConstructor;
//import lombok.AllArgsConstructor;
//
//@Entity
//@Table(name = "leave_balances")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class LeaveBalance {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "employee_id", nullable = false)
//    private Employee employee;
//
//    @Column(nullable = false)
//    private Integer year;
//
//    private Integer casualLeave;
//
//    private Integer sickLeave;
//
//    private Integer paidLeave;
//}