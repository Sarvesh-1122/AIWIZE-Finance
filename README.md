# AIWIZE Finance

AIWIZE Finance is a Spring Boot based loan and finance management application.

## Technology Stack
- Java
- Spring Boot
- Spring Data JPA / Hibernate
- Spring Security
- Maven
- HTML, CSS and JavaScript
- Relational database (configured through environment variables)

## Main Modules
- Branch Management
- Credit Policy Management
- Customer Management
- Employee Management
- Loan Application Management
- Loan Management
- Loan Document Management
- EMI Schedule Management
- Payment Management

## Project Structure
The backend follows a layered architecture:
- controller – REST API endpoints
- service and service/impl – business logic
- repository – data access
- entity – JPA entities
- dto/request and dto/response – API request and response models
- config – application configuration
- exception – global exception handling

Frontend pages and assets are under src/main/resources/static.

## Configuration
Set these environment variables before running the application:
- DB_URL
- DB_USERNAME
- DB_PASSWORD

Do not commit real credentials or secrets.

## Run Locally
1. Configure the database environment variables.
2. Run ./mvnw spring-boot:run (Linux/macOS) or mvnw.cmd spring-boot:run (Windows).

The application uses port 8080 by default.

## Build
Run ./mvnw clean package.





## 📸 Project Screenshots

### 1. Admin Dashboard
![Admin Dashboard](screenshots/admin-dashboard.webp)

### 2. Branch Management
![Branch Management](screenshots/branch-management.webp)

### 3. Customer Management
![Customer Management](screenshots/customer-management.webp)

### 4. Employee Management
![Employee Management](screenshots/employee-management.webp)

### 5. Credit Policy Management
![Credit Policy Management](screenshots/credit-policy-management.webp)

### 6. Loan Application Management
![Loan Application](screenshots/loan-application-management.webp)

### 7. Loan Management
![Loan Management](screenshots/loan-management.webp)

### 8. EMI Schedule Management
![EMI Schedule](screenshots/emi-schedule-management.webp)

### 9. Payment Management
![Payment Management](screenshots/payment-management.webp)

### 10. Loan Document Management
![Loan Documents](screenshots/loan-document-management.webp)
