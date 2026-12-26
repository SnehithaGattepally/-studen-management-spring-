# Student Management System using Spring Framework

## Project Overview
The Student Management System is a Java-based application developed using the Spring Framework (without Spring Boot).

It manages student information using CRUD operations. The project follows a layered architecture with Model, Repository, Service, and Configuration layers.

## Technologies Used
- Java 11
- Spring Framework 5.3.39
- Maven
- Eclipse IDE
- Git and GitHub

## Project Structure

```text
student-management-spring
│
├── src/main/java
│   └── com.training.student
│       ├── config
│       │   └── AppConfig.java
│       ├── model
│       │   └── Student.java
│       ├── repository
│       │   ├── StudentRepository.java
│       │   └── InMemoryStudentRepository.java
│       ├── service
│       │   └── StudentService.java
│       └── Main.java
│
├── pom.xml
└── README.md
```

## Features

- Add new students
- View all students
- Search students by ID
- Update student details
- Delete students
- Validate student information
- Prevent duplicate student IDs
- Handle missing student records

## Spring Concepts Used

- Inversion of Control (IoC)
- Dependency Injection (DI)
- Spring IoC Container
- Spring Beans
- Java-based Configuration
- @Configuration and @Bean
- Constructor Injection

## How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse as an Existing Maven Project.
3. Ensure JDK 11 is configured.
4. Update Maven dependencies.
5. Open `Main.java`.
6. Right-click and select Run As → Java Application.

## Storage

Student records are stored temporarily using an ArrayList. No external database is used.

## Author

Student Management System – Spring Framework Assignment