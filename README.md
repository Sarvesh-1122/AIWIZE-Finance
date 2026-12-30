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




## ⚙️ How to Run Locally

Follow these steps to run AIWIZE Finance on your local machine.

### Prerequisites

- Java JDK
- Apache Maven (optional, Maven Wrapper is included)
- MySQL Server
- Git
- Spring Tool Suite (STS) or Eclipse IDE

### Installation Steps

**1. Clone the repository**

```bash
git clone https://github.com/Sarvesh-1122/AIWIZE-Finance.git
```

**2. Navigate to the project directory**

```bash
cd AIWIZE-Finance
```

**3. Configure database environment variables**

Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

**4. Run the application on Windows**

```bash
mvnw.cmd spring-boot:run
```

**5. Access the application**

```text
http://localhost:8080
```





## 🏗️ Build Instructions

To build the project and generate the executable JAR file, run:

**Windows:**

```bash
mvnw.cmd clean package
```

**Linux/macOS:**

```bash
./mvnw clean package
```

The generated JAR file will be available inside the `target/` directory.




## 🔗 API Documentation

The application exposes RESTful APIs for managing the loan application lifecycle.

API modules include:

- Customer Management
- Employee Management
- Branch Management
- Credit Policy Management
- Loan Application Management
- Loan Management
- Loan Document Management
- EMI Schedule Management
- Payment Management

**Base URL:**

```text
http://localhost:8080
```





## 👨‍💻 Author

**Sarvesh Yadav**

- GitHub: [Sarvesh-1122](https://github.com/Sarvesh-1122)
- LinkedIn: [Sarvesh Yadav](https://www.linkedin.com/in/sarvesh-yadav-131b46317)




