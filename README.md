# Construction Management System

A beginner-friendly full-stack **Construction Management System** built with:
- **Backend:** Java + Spring Boot
- **Frontend:** HTML, CSS, JavaScript (served as static files by Spring Boot)
- **Database:** MySQL

## Features

1. **User Login System**
   - Admin login
   - Worker/Engineer login
2. **Project Management**
   - Create project
   - View all projects
3. **Task Management**
   - Add task under project
   - Assign to worker/engineer
   - Update status (Pending, In Progress, Completed)
4. **Material Management**
   - Add materials
   - Track quantity and usage
5. **Expense Tracking**
   - Add expenses
   - Dashboard shows total expenses
6. **Daily Progress Tracking**
   - Add daily update
   - Optional image URL
7. **Dashboard**
   - Project/task/expense summary
   - Upcoming deadline alerts (next 2 days)
8. **Notifications (basic)**
   - Deadline alerts on dashboard
9. **Simple UI**
   - Clean responsive web page

## Folder Structure

```
construction-management-system/
├── pom.xml
├── src/main/java/com/example/construction
│   ├── ConstructionManagementSystemApplication.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── ProjectController.java
│   │   ├── TaskController.java
│   │   ├── MaterialController.java
│   │   ├── ExpenseController.java
│   │   ├── DailyProgressController.java
│   │   └── DashboardController.java
│   ├── dto/
│   │   ├── LoginRequest.java
│   │   └── LoginResponse.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Role.java
│   │   ├── Project.java
│   │   ├── Task.java
│   │   ├── TaskStatus.java
│   │   ├── Material.java
│   │   ├── Expense.java
│   │   └── DailyProgress.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── ProjectRepository.java
│   │   ├── TaskRepository.java
│   │   ├── MaterialRepository.java
│   │   ├── ExpenseRepository.java
│   │   └── DailyProgressRepository.java
│   └── service/
│       └── NotificationService.java
├── src/main/resources
│   ├── application.properties
│   ├── data.sql
│   └── static/
│       ├── index.html
│       ├── style.css
│       └── app.js
└── README.md
```

## Prerequisites

- Java 17+
- Maven 3.9+
- MySQL 8+

## Database Setup

1. Start MySQL.
2. Ensure credentials match `src/main/resources/application.properties`:
   - URL: `jdbc:mysql://localhost:3306/construction_db...`
   - Username: `root`
   - Password: `root`
3. You can change these values based on your local setup.

## Run the Project

1. Build the project:
   ```bash
   mvn clean install
   ```

2. Start the app:
   ```bash
   mvn spring-boot:run
   ```

3. Open in browser:
   ```
   http://localhost:8080
   ```

## Default Login Users

Inserted automatically from `data.sql`:
- Admin: `admin` / `admin123`
- Worker: `worker1` / `worker123`
- Engineer: `engineer1` / `engineer123`

## Notes

- This is intentionally simple and beginner-friendly.
- Passwords are plain text for demo only (not for production).
- Optional image upload is implemented as image URL entry.
