# Spring Boot CRUD User Application

This is a simple **Spring Boot CRUD application** that demonstrates how to perform  
**Create, Read, Update, and Delete (CRUD)** operations using:

- Spring Boot
- Spring Data JPA
- MySQL
- REST APIs
- DTO pattern
- Constructor Injection

---

## 🚀 Features

- Create multiple users at once
- Get all users
- Get user by ID
- Update user details
- Delete user by ID
- Clean layered architecture (Controller → Service → Repository)
- Uses DTO for request handling

---

## 🧱 Project Structure
```
com.example.springbootcruduser
│
├── controller
│ └── UserController.java
│
├── service
│ └── UserService.java
│
├── repository
│ └── UserRepository.java
│
├── entity
│ └── User.java
│
├── dto
│ └── UserDto.java
│
└── SpringbootCrudUserApplication.java
```
//Update application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/crud_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


## Simple REST APIs

Base URL:
http://localhost:8080/api/users

### Create Users
POST http://localhost:8080/api/users

### Get All Users
GET http://localhost:8080/api/users

### Get User By Id
GET http://localhost:8080/api/users/{id}

### Update User
PUT http://localhost:8080/api/users/{id}

### Delete User
DELETE http://localhost:8080/api/users/{id}
