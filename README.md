# Digital Wallet Backend

A backend application for a digital wallet system built using Spring Boot and PostgreSQL. The project is inspired by digital wallet platforms such as Paytm and PhonePe and focuses on security, scalability, and clean architecture principles.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok
- MapStruct
- Postman

---

## Current Progress

### Day 1: Project Setup and Domain Modeling

Completed:

- Spring Boot project setup
- PostgreSQL database integration
- JPA and Hibernate configuration
- Entity layer design
- Repository layer setup
- DTO structure
- Exception handling structure
- Basic API testing

### Day 2: Authentication Module

Completed:

- User registration
- User login
- User logout
- Password encryption using BCrypt
- JWT generation and validation
- Spring Security configuration
- Custom UserDetailsService implementation
- Authentication and authorization flow

---

## Entities

- User
- Wallet
- Address
- KYC
- Transaction

---

## Project Structure

```text
src
└── main
    └── java
        └── com
            └── wallet
                ├── config
                ├── controller
                ├── dto
                │   ├── request
                │   └── response
                ├── entity
                ├── enums
                ├── exception
                ├── mapper
                ├── repository
                └── service
                    └── impl
```

---

## Authentication Flow

```text
Client Request
       │
       ▼
AuthController
       │
       ▼
AuthService
       │
       ▼
AuthenticationManager
       │
       ▼
DaoAuthenticationProvider
       │
       ▼
UserDetailsService
       │
       ▼
PostgreSQL Database
       │
       ▼
JWT Generation
       │
       ▼
Response Sent To Client
```

---

## Implemented Features

- ✅ User registration
- ✅ User login
- ✅ User logout
- ✅ JWT authentication
- ✅ Password encryption using BCrypt
- ✅ Exception handling
- ✅ Entity mapping using MapStruct

---

## Upcoming Features

- KYC verification
- Wallet creation and management
- Wallet-to-wallet money transfer
- Transaction history
- Beneficiary management
- QR-based payments
- Notifications

---

## API Endpoints

### Authentication APIs

| Method | Endpoint             | Description      |
| ------ | -------------------- | ---------------- |
| POST   | `/api/auth/register` | Register a user  |
| POST   | `/api/auth/login`    | Authenticate user |
| POST   | `/api/auth/logout`   | Logout user      |

---

## Author

**Ritesh Bhardwaj**

GitHub: https://github.com/RiteshBh1104

LinkedIn: https://www.linkedin.com/in/riteshbhardwaj1104/

---