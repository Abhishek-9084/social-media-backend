# Zosh Social Media Backend

A scalable RESTful backend for a Social Media application built using -
**Spring Boot 3**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, and **MySQL**. 
The project provides secure user authentication and core social media functionalities through REST APIs.

---

## Features

- User Registration & Login
- JWT-based Authentication & Authorization
- Secure Password Encryption
- User Profile Management
- Create, Update & Delete Posts
- Like & Unlike Posts
- Comment on Posts
- Follow & Unfollow Users
- RESTful API Architecture
- MySQL Database Integration
- Layered Architecture (Controller, Service, Repository)

---

## Tech Stack

| Technology | Version |
|------------|---------|
| Java | 17 |
| Spring Boot | 3.3.2 |
| Spring Security | Latest |
| Spring Data JPA | Latest |
| JWT | 0.11.5 |
| MySQL | Latest |
| Maven | Latest |
| Lombok | Latest |

---

## Project Structure

```
src
├── main
│   ├── java
│   │   └── com.zosh
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── repository
│   │       ├── security
│   │       ├── service
│   │       └── ZoshSocialMediaApplication.java
│   └── resources
│       └── application.properties
```

---

## Prerequisites

- Java 17
- Maven
- MySQL
- Spring Tool Suite / IntelliJ IDEA

---

## Installation

### 1. Clone the Repository

```bash
git clone https://github.com/Abhishek-9084/social-media-backend.git
```

### 2. Navigate to the Project

```bash
cd social-media-backend
```

### 3. Configure MySQL

Create a MySQL database.

```sql
CREATE DATABASE social_media;
```

Update your `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/social_media
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

---

### 4. Run the Project

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

---

## Authentication

The project uses **JWT (JSON Web Token)** for authentication.

Typical workflow:

1. Register
2. Login
3. Receive JWT Token
4. Send the token in the Authorization header

```
Authorization: Bearer YOUR_JWT_TOKEN
```

---

## API Endpoints

### Authentication

- POST /auth/signup
- POST /auth/login

### Users

- GET /users/profile
- PUT /users/profile

### Posts

- POST /posts
- GET /posts
- PUT /posts/{id}
- DELETE /posts/{id}

### Likes

- POST /posts/{id}/like

### Comments

- POST /posts/{id}/comment

### Follow

- POST /users/{id}/follow

---

## Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Security
- Spring Data JPA
- MySQL Connector/J
- JJWT
- Lombok

---

## Future Improvements

- Image Upload Support
- Notifications
- Real-time Chat
- WebSocket Integration
- Email Verification
- Password Reset
- Docker Deployment
- Unit & Integration Tests

---

## Author

**Abhishek Ranjan**

- GitHub: https://github.com/Abhishek-9084
- LinkedIn: *(Add your LinkedIn profile URL here)*

---

## License

This project is developed for learning and portfolio purposes.
