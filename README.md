# HRMS - Human Resource Management System

This is a backend project I built using Spring Boot. It handles all the basic HR tasks a company needs - managing employees, tracking attendance, handling leave requests, and generating payroll.

I built this project to understand how real backend systems work - not just simple CRUD operations, but actual business logic like the kind used in real companies.

---

## What This Project Does

In simple words, this is a mini HR system for a company where:

- Admin/HR can add new employees to the system
- Every employee can create their own login and use the system
- Employees can mark their daily attendance (check-in, check-out)
- Employees can apply for leave
- Leave first goes to the Manager for approval, then to HR for final approval
- Every month, employee payroll (salary) can be generated

---

## Features

### 1. Authentication (Login System)
- Every user can create an account using email and password
- On login, a security token (JWT) is generated, which is used for every request after that
- There are different roles - ADMIN, HR, MANAGER, and EMPLOYEE
- Each role can only access the features it's allowed to

### 2. Employee Management
- Add a new employee
- View and update employee details
- Terminate an employee (soft delete - the record isn't removed, only the status changes)
- Each employee can be assigned a manager (just like a real company hierarchy)

### 3. Department Management
- Create departments for the company (like IT, Sales, HR, etc.)
- Update or delete departments
- A department with active employees can't be deleted - employees need to be reassigned first

### 4. Attendance System
- Employees can check in and check out daily
- The system automatically calculates total working hours
- Only one check-in/check-out is allowed per day
- Monthly attendance reports can be viewed

### 5. Leave Management
- Employees can apply for leave (Casual, Sick, or Paid)
- The Manager approves it first
- Then HR gives the final approval
- Once approved by HR, leave days are automatically deducted from the employee's leave balance
- Manager or HR can also reject a leave request, with a reason

### 6. Payroll System
- Employee salary can be generated every month
- Basic salary, allowances, tax, and deductions are combined to calculate the final net salary
- Employees can view their past payslips

---

## Tech Stack

| Component | Technology Used |
|---|---|
| Programming Language | Java |
| Framework | Spring Boot |
| Database | MySQL |
| Security | Spring Security + JWT |
| Database Access | Spring Data JPA (Hibernate) |
| Build Tool | Maven |

---

## Project Structure

I organized the code into layers to keep everything clean:

\```
controller/     -> handles incoming API requests
service/        -> business logic interfaces
serviceImpl/    -> actual business logic implementation
repository/     -> database access layer
entity/         -> database table structures
dto/            -> request and response data formats
mapper/         -> converts between entity and dto
exceptions/     -> custom error handling
jwt/            -> login and security related code
enums/          -> fixed values like Role, Status, etc.
\```

I kept this separation because it makes the code easier to understand, and if something needs to change later, I only need to touch that specific layer instead of the whole codebase.

---

## Database Design

The system is built around 8 main tables:

- **User** - stores login credentials and role
- **Employee** - full employee details (name, salary, department, manager, etc.)
- **Department** - company departments
- **Attendance** - daily attendance records
- **LeaveRequest** - leave applications and their status
- **LeaveBalance** - tracks how many leave days each employee has left
- **Payroll** - monthly salary records

**One thing I'm proud of** - the Employee table references itself (self-referencing relationship), so the system knows which employee reports to which manager. This is what makes the manager-approval feature possible for leave requests.

---

## How Security Works

- Passwords are never stored as plain text - they're encrypted using BCrypt
- On login, a JWT token is issued that stays valid for 24 hours
- Every protected API requires this token to be sent with the request
- Different roles (ADMIN, HR, MANAGER, EMPLOYEE) have different permissions - for example, only ADMIN can remove an employee, not a regular employee

---

## How to Run This Project

1. Create a database in MySQL:
   \```sql
CREATE DATABASE hrms_db;
\```

2. Add your database details (username, password) in `application.properties`

3. Open the project in IntelliJ or any IDE and run it - all tables will be created automatically

4. Use Postman or any API testing tool to test the endpoints

---

## What I Learned From This Project

- How to design real business logic (like a multi-level leave approval workflow)
- How to design database relationships (one-to-one, many-to-one, self-referencing)
- How to implement security properly (JWT, role-based access control)
- How to handle errors the right way - no error should fail silently
- How to keep code clean and organized so it's easy to understand later

---

## Future Improvements

- Add automated tests (not implemented yet)
- Link attendance data to automatic salary deductions
- Email notifications (e.g., notify employee when leave is approved)
- Build a frontend for this backend
- Add a forgot-password feature

---


# HRMS - API Documentation

This document lists all the REST APIs available in this project, along with the required headers and JSON request bodies. Use this as a reference while testing with Postman.

**Base URL:** `http://localhost:8080`

---

## 🔐 AUTH APIs

### 1. Register
```
POST /register
```
**Headers:** None required
**Body (JSON):**
```json
{
  "email": "rahul@company.com",
  "password": "rahul@123"
}
```

### 2. Login
```
POST /login
```
**Headers:** None required
**Body (JSON):**
```json
{
  "email": "rahul@company.com",
  "password": "rahul@123"
}
```
> The response contains a `jwtToken`. Save it — you'll need it for almost every other request.

### 3. Change Role
```
PUT /updateRole/{userId}
```
**Headers:** `Authorization: Bearer <ADMIN token>`
**Body (JSON):**
```json
{
  "newRole": "MANAGER"
}
```

---

## 🏢 DEPARTMENT APIs

### 4. Create Department
```
POST /createDepartment
```
**Headers:** `Authorization: Bearer <ADMIN token>`
**Body (JSON):**
```json
{
  "depName": "IT",
  "description": "Handles all technical work"
}
```

### 5. Get All Departments
```
GET /getAllDepartment
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body:** None

### 6. Get Department By Id
```
GET /getDepartmentById/{id}
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body:** None

### 7. Update Department
```
PUT /updateDepartment/{id}
```
**Headers:** `Authorization: Bearer <ADMIN token>`
**Body (JSON):**
```json
{
  "depName": "IT & Engineering",
  "description": "Updated description"
}
```

### 8. Delete Department
```
DELETE /deleteDepartment/{id}
```
**Headers:** `Authorization: Bearer <ADMIN token>`
**Body:** None

---

## 👤 EMPLOYEE APIs

### 9. Create Employee
```
POST /createEmployee
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body (JSON):**
```json
{
  "email": "rahul@company.com",
  "empName": "Rahul Sharma",
  "phoneNo": 9876543210,
  "DOB": "1998-05-15T00:00:00",
  "gender": "MALE",
  "joinDate": "2026-08-14T00:00:00",
  "salary": 45000,
  "address": "Rewari, Haryana",
  "departmentId": 1,
  "managerId": null
}
```

### 10. Get All Employees
```
GET /getAllEmployee
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body:** None

### 11. Get Employee By Id
```
GET /getEmpById/{id}
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body:** None

### 12. Update Employee
```
PUT /updateEmployee/{id}
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body (JSON):**
```json
{
  "email": "rahul@company.com",
  "empName": "Rahul Sharma",
  "phoneNo": 9876543210,
  "DOB": "1998-05-15T00:00:00",
  "gender": "MALE",
  "joinDate": "2026-08-14T00:00:00",
  "salary": 50000,
  "address": "Updated Address",
  "departmentId": 1,
  "managerId": 2
}
```

### 13. Terminate Employee
```
DELETE /employeeTerminate/{id}
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body:** None

### 14. Get Employees By Department
```
GET /empBydepartment/{departmentId}
```
**Headers:** `Authorization: Bearer <ADMIN/HR token>`
**Body:** None

---

## 🕐 ATTENDANCE APIs

### 15. Check In
```
POST /checkIn/{employeeId}
```
**Headers:** `Authorization: Bearer <any logged-in user's token>`
**Body:** None

### 16. Check Out
```
POST /checkOut/{employeeId}
```
**Headers:** `Authorization: Bearer <token>`
**Body:** None

### 17. Monthly Attendance
```
GET /monthlyAttendance/{employeeId}?month=8&year=2026
```
**Headers:** `Authorization: Bearer <token>`
**Body:** None
**Query Params:** `month`, `year` (pass them in the URL as shown above)

---

## 🌴 LEAVE APIs

### 18. Apply Leave
```
POST /applyLeave/{employeeId}
```
**Headers:** `Authorization: Bearer <token>`
**Body (JSON):**
```json
{
  "leaveType": "CASUAL",
  "startDate": "2026-08-20",
  "endDate": "2026-08-22",
  "reason": "Family function"
}
```
> `leaveType` only accepts: `CASUAL`, `SICK`, `PAID`

### 19. Manager Approve
```
PUT /leaves/{leaveId}/managerApprove/{managerId}
```
**Headers:** `Authorization: Bearer <MANAGER token>`
**Body:** None

### 20. HR Approve
```
PUT /leaves/{leaveId}/hrApprove/{hrId}
```
**Headers:** `Authorization: Bearer <HR token>`
**Body:** None

### 21. Reject Leave
```
PUT /rejectLeave/{leaveId}
```
**Headers:** `Authorization: Bearer <MANAGER/HR token>`
**Body (JSON):**
```json
{
  "rejectionReason": "Insufficient staff during this period"
}
```

### 22. Leave History
```
GET /leaveHistory/{employeeId}
```
**Headers:** `Authorization: Bearer <token>`
**Body:** None

### 23. Pending Approvals For Manager
```
GET /pendingApprovals/{managerId}
```
**Headers:** `Authorization: Bearer <MANAGER token>`
**Body:** None

---

## 💰 PAYROLL APIs

### 24. Generate Payroll
```
POST /payroll/generate/{employeeId}?month=8&year=2026
```
**Headers:** `Authorization: Bearer <ADMIN token>`
**Body:** None
**Query Params:** `month`, `year`

### 25. Get Payslip
```
GET /payroll/payslip/{employeeId}?month=8&year=2026
```
**Headers:** `Authorization: Bearer <token>`
**Body:** None
**Query Params:** `month`, `year`

### 26. Payroll History
```
GET /payroll/history/{employeeId}
```
**Headers:** `Authorization: Bearer <token>`
**Body:** None

---

## 📋 Quick Summary

| Needs a JSON Body | No Body Needed |
|---|---|
| Register, Login, Change Role, Create/Update Department, Create/Update Employee, Apply Leave, Reject Leave | All other GET/DELETE endpoints + check-in, check-out, and approval endpoints |

---

## Suggested Testing Order

1. Log in as ADMIN (a default admin account is created automatically on first run)
2. Create a Department → note its `id`
3. Create an Employee using that `departmentId` → note the `empId`
4. Register + log in as that employee → get their JWT
5. Add the token to Postman's Authorization tab (`Bearer Token`) for all further requests
6. Test Attendance, Leave, and Payroll flows using this setup

## Database Schema

The project uses 7 main tables. Since `spring.jpa.hibernate.ddl-auto=update` is set, Hibernate creates all tables automatically when the app runs - you don't need to run this manually. This is just here for reference.

\```sql
CREATE DATABASE IF NOT EXISTS hrms_db;
USE hrms_db;

-- 1. USERS
CREATE TABLE users (
user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
user_email VARCHAR(150) NOT NULL UNIQUE,
password VARCHAR(255) NOT NULL,
role VARCHAR(20) NOT NULL
);

-- 2. DEPARTMENT
CREATE TABLE department (
department_id BIGINT AUTO_INCREMENT PRIMARY KEY,
department_name VARCHAR(100) NOT NULL UNIQUE,
description VARCHAR(255)
);

-- 3. EMPLOYEES
CREATE TABLE employees (
emp_id BIGINT AUTO_INCREMENT PRIMARY KEY,
email VARCHAR(150) NOT NULL,
emp_name VARCHAR(100) NOT NULL,
phoneNo BIGINT NOT NULL,
DOB DATETIME,
Gender VARCHAR(10),
join_Date DATETIME NOT NULL,
Salary BIGINT,
Status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
Address VARCHAR(255),
user_id BIGINT,
department_id BIGINT,
manager_id BIGINT,
CONSTRAINT fk_emp_user FOREIGN KEY (user_id) REFERENCES users(user_id),
CONSTRAINT fk_emp_department FOREIGN KEY (department_id) REFERENCES department(department_id),
CONSTRAINT fk_emp_manager FOREIGN KEY (manager_id) REFERENCES employees(emp_id)
);

-- 4. ATTENDANCES
CREATE TABLE attendances (
atd_id BIGINT AUTO_INCREMENT PRIMARY KEY,
attendance_date DATE,
In_time TIME,
Out_time TIME,
work_Hr DOUBLE,
status VARCHAR(20) NOT NULL,
employee_id BIGINT NOT NULL,
CONSTRAINT fk_attendance_employee FOREIGN KEY (employee_id) REFERENCES employees(emp_id)
);

-- 5. LEAVE_BALANCES
CREATE TABLE leave_balances (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
employee_id BIGINT NOT NULL,
year INT NOT NULL,
casual_leave INT,
sick_leave INT,
paid_leave INT,
CONSTRAINT fk_balance_employee FOREIGN KEY (employee_id) REFERENCES employees(emp_id),
CONSTRAINT uq_employee_year UNIQUE (employee_id, year)
);

-- 6. LEAVE_REQUESTS
CREATE TABLE leave_requests (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
employee_id BIGINT NOT NULL,
leave_Type VARCHAR(20) NOT NULL,
start_Date DATE NOT NULL,
end_Date DATE NOT NULL,
reason VARCHAR(255) NOT NULL,
leave_Status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
approved_by BIGINT,
approved_at DATETIME,
rejection_reason VARCHAR(255),
applied_on DATETIME,
CONSTRAINT fk_leave_employee FOREIGN KEY (employee_id) REFERENCES employees(emp_id),
CONSTRAINT fk_leave_approver FOREIGN KEY (approved_by) REFERENCES employees(emp_id)
);

-- 7. PAYROLL
CREATE TABLE payroll (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
employee_id BIGINT NOT NULL,
month INT NOT NULL,
year INT NOT NULL,
basic_salary DECIMAL(10,2) NOT NULL,
allowances DECIMAL(10,2) NOT NULL,
deductions DECIMAL(10,2) NOT NULL,
tax DECIMAL(10,2) NOT NULL,
net_salary DECIMAL(10,2) NOT NULL,
status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
generatedAt DATETIME,
CONSTRAINT fk_payroll_employee FOREIGN KEY (employee_id) REFERENCES employees(emp_id),
CONSTRAINT uq_employee_month_year UNIQUE (employee_id, month, year)
);
\```



## Built By

Manish Yadav
BCA Student, working towards becoming a Java Backend Developer