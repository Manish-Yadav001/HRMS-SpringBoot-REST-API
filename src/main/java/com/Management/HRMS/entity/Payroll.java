//package com.Management.HRMS.entity;
//
//import com.Management.HRMS.enums.PayrollStatus;
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//import lombok.NoArgsConstructor;
//import lombok.AllArgsConstructor;
//import org.hibernate.annotations.CreationTimestamp;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "payroll")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class Payroll {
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
//    private Integer month;
//
//    @Column(nullable = false)
//    private Integer year;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal basicSalary;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal allowances;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal deductions;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal tax;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal netSalary;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private PayrollStatus status = PayrollStatus.PENDING;
//
//    @CreationTimestamp
//    @Column(updatable = false)
//    private LocalDateTime generatedAt;
//}
