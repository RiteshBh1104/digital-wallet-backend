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

### Day 3: User Management Module

Completed:

- Get current user profile
- Update user profile details
- Soft delete user account
- Search users
- Pagination and sorting for user listing
- Secured user-specific operations using JWT authentication
- DTO-based request and response handling

### Day 4: KYC Verification Module

Completed:

- KYC submission functionality
- KYC details management
- KYC status tracking
- KYC verification workflow
- DTO-based request and response handling
- Entity relationship mapping for KYC module
- Validation handling for KYC data

### Day 5: Admin Panel Module

Completed:

- Admin dashboard APIs
- View all users
- Search users
- Pagination and sorting
- Update wallet status
- Enable/Disable user accounts (Soft Delete)
- Role-based authorization using Spring Security
- Admin-specific secured endpoints
- DTO-based request and response handling
---

### Day 6: Wallet Module

Completed:

* Wallet profile API
* Check wallet balance
* Add money to wallet
* Send money between wallets
* Receiver wallet validation
* Insufficient balance validation
* Daily transfer limit validation
* Daily transferred amount tracking
* Self-transfer prevention
* Wallet freeze/unfreeze functionality
* Wallet status validation
* Transaction record creation for successful transfers
* Reference number generation for transactions
* Transactional wallet operations using `@Transactional`
* Spring Scheduler configuration
* Automated daily transfer-limit reset
* Daily transferred amount reset
* `lastTransferAt` tracking for wallet transfers
* Scheduled JPQL update query using `@Modifying`
* Transaction management for scheduled database updates using `@Transactional`
* Automated recurring wallet-limit management
---


### Day 7: Transaction Module

Completed:

* Send transaction history API
* Received transaction history API
* Complete transaction history API
* Transactions between two users API
* Search transactions using email or phone number
* Pagination for transaction history
* Sorting support for transaction records
* Search support for transaction records
* Sender details in transaction response
* Receiver details in transaction response
* Transaction amount and timestamp
* Unique transaction reference number
* JPQL-based transaction queries
* DTO projection for transaction responses
* Send and receive transaction filtering based on wallet relationships
* User-specific transaction history using the authenticated user