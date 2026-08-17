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

## Built By

Manish Yadav
BCA Student, working towards becoming a Java Backend Developer