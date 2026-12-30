# AIWIZE Finance – Loan Application Management System

AIWIZE Finance is a Java-based Loan Application Management System designed to simplify and manage the complete loan lifecycle, including customer registration, loan applications, loan approvals, EMI schedules, payments, and document verification.

## 🛠️ Technology Stack

### Backend Development
- Java
- Spring Boot
- Spring Data JPA
- Hibernate (ORM)
- Spring Security (Authentication & Authorization)
- RESTful APIs

### Frontend Development
- HTML5
- CSS3
- JavaScript

### Database
- MySQL
- MySQL Workbench

### Build & Development Tools
- Apache Maven
- Spring Tool Suite (STS)
- Git
- GitHub




## 🚀 Key Features

- **Admin Dashboard:** View overall system statistics and manage loan operations.
- **Branch Management:** Add, update, and manage bank branches.
- **Credit Policy Management:** Manage loan policies and credit eligibility criteria.
- **Customer Management:** Register and maintain customer information.
- **EMI Schedule Management:** Generate and manage customer EMI schedules.
- **Employee Management:** Manage employee details and records.
- **Loan Application Management:** Submit, track, and process loan applications.
- **Loan Document Management:** Upload, verify, and manage loan-related documents.
- **Loan Management:** Manage approved loans and loan account details.
- **Payment Management:** Record and track loan payments and transactions.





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





## 📁 Project Structure

```text
AIWIZE-Finance/
│
├── src/
│   ├── main/
│   │   ├── java/com/aiwize/finance/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   │   └── impl/
│   │   │   ├── repository/
│   │   │   ├── entity/
│   │   │   ├── dto/
│   │   │   │   ├── request/
│   │   │   │   └── response/
│   │   │   ├── config/
│   │   │   └── exception/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       └── application.properties
│   │
│   └── test/
│
├── screenshots/
├── .gitignore
├── README.md
├── pom.xml
├── mvnw
└── mvnw.cmd
```




## 🗄️ Database Configuration

AIWIZE Finance uses a relational database to store and manage customer, employee, loan application, loan, EMI schedule, payment, and document information.

### Database Setup

1. Install and configure MySQL Server.
2. Create the project database.
3. Configure database connection details using environment variables.

### Environment Variables

| Variable | Description |
|---|---|
| `DB_URL` | Database connection URL |
| `DB_USERNAME` | Database username |
| `DB_PASSWORD` | Database password |

**Security Note:** Never commit actual database credentials, passwords, or sensitive information to GitHub.
