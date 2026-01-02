# Employee Attendance & Leave Management System

## 📌 Overview
Employee Attendance & Leave Management System is a backend application built using Java and Spring Boot.  
It helps organizations manage employee attendance, leave requests, and administrative approvals using REST APIs.

---

## 🚀 Features

### 👤 Employee Management
- Create and manage employees
- Role-based access (EMPLOYEE, ADMIN)
- Input validation and exception handling

### 🕘 Attendance Management
- Employee check-in and check-out
- One attendance record per employee per day
- Attendance history and date range filtering

### 🏖️ Leave Management
- Apply for leave with start and end dates
- Leave status: PENDING, APPROVED, REJECTED
- Admin approval and rejection of leave requests

### 🔐 Security
- Role-Based Access Control using Spring Security
- HTTP Basic Authentication
- Protected admin endpoints

---

## 🧱 Architecture
The application follows layered architecture:

Controller → Service → Repository → Database

---

## 🛠️ Tech Stack
- Java
- Spring Boot
- Spring Security
- Hibernate / JPA
- MySQL
- Postman
- IntelliJ IDEA

---

## 🔐 Roles

| Role | Access |
|----|----|
EMPLOYEE | Attendance, apply leave, view history |
ADMIN | Approve/reject leaves, view pending requests |

---

## 📡 API Endpoints

### Attendance
POST /api/attendance/check-in/{employeeId}
POST /api/attendance/check-out/{employeeId}
GET /api/attendance/employee/{employeeId}

### Leave

POST /api/leaves/apply/{employeeId}
GET /api/leaves/employee/{employeeId}


### Admin

GET /api/leaves/pending
POST /api/leaves/approve/{leaveId}
POST /api/leaves/reject/{leaveId}


---

## 🧪 Testing
APIs tested using Postman with proper role-based authentication.

---

## 📌 Future Enhancements
- JWT authentication
- Frontend integration
- Leave balance tracking

---

## 👨‍💻 Author
Tusar Kumar Parida  
B.Tech CSE | Java Backend Developer
