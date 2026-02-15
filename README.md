# Task Tracking System

A comprehensive task management system built with Spring Boot 4.0, providing robust task tracking capabilities with user authentication and authorization.

## Table of Contents

- [Overview](#overview)
- [Features](#features) 
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Project Structure](#project-structure)
- [Testing](#testing)
- [Contact](#contact)
- [License](#license)

## Overview

The Task Tracking System is a Spring Boot application designed to help teams and individuals manage tasks efficiently. It provides secure user authentication, task management with comments, and comprehensive RESTful APIs for integration.

## Features

- 🔐 **User Authentication & Authorization**: Secure JWT-based authentication with Spring Security
- 📋 **Task Management**: Create, update, delete, and track tasks
- 💬 **Task Comments**: Add and manage comments on tasks
- 🔒 **Role-Based Access Control**: Different permissions for users and administrators
- 📊 **Data Persistence**: MySQL database integration with JPA/Hibernate
- 📖 **API Documentation**: Interactive Swagger/OpenAPI documentation
- ✅ **Input Validation**: Robust validation using Spring Boot Validation
- 🧪 **Comprehensive Testing**: Unit and integration tests with Spring Boot Test

## Technology Stack

- **Framework**: Spring Boot 4.0.0
- **Language**: Java 21
- **Database**: MySQL
- **Security**: Spring Security with JWT (JSON Web Tokens)
- **ORM**: Spring Data JPA / Hibernate
- **API Documentation**: SpringDoc OpenAPI 3
- **Build Tool**: Maven
- **Additional Libraries**:
  - Lombok for reducing boilerplate code
  - Spring WebFlux for reactive programming support
  - BCrypt for password encryption

## Prerequisites

Before running this application, ensure you have the following installed:

- Java Development Kit (JDK) 21 or higher
- Maven 3.6+
- MySQL 8.0+
- Git (for cloning the repository)

## Installation

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd task_tracking_system
   ```

2. **Set up MySQL database**:
   ```sql
   CREATE DATABASE task_tracking_db;
   CREATE USER 'taskuser'@'localhost' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON task_tracking_db.* TO 'taskuser'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Configure database connection**:
   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/task_tracking_db
   spring.datasource.username=taskuser
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

4. **Install dependencies**:
   ```bash
   ./mvnw clean install
   ```

## Configuration

### Application Properties

Configure the following in `application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/task_tracking_db
spring.datasource.username=taskuser
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT Configuration
jwt.secret=your_jwt_secret_key
jwt.expiration=86400000

# Swagger/OpenAPI Configuration
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

## Running the Application

### Using Maven Wrapper

```bash
./mvnw spring-boot:run
```

### Using Maven

```bash
mvn spring-boot:run
```

### Using Java

```bash
./mvnw package
java -jar target/task_tracking_system-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## API Documentation

Once the application is running, access the interactive API documentation:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Spec**: http://localhost:8080/api-docs

## Project Structure

```
task_tracking_system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── airtribe/
│   │   │       └── task_tracking_system/
│   │   │           ├── TaskTrackingSystemApplication.java
│   │   │           ├── bean/          # Configuration beans
│   │   │           ├── constants/     # Application constants
│   │   │           ├── controller/    # REST controllers
│   │   │           ├── entity/        # JPA entities
│   │   │           ├── enums/         # Enumeration types
│   │   │           ├── exceptions/    # Custom exceptions
│   │   │           ├── repository/    # Data repositories
│   │   │           ├── security/      # Security configuration
│   │   │           ├── service/       # Business logic
│   │   │           └── utils/         # Utility classes
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/                      # Test classes
├── pom.xml
└── README.md
```

## Testing

### Run all tests

```bash
./mvnw test
```

### Run specific test class

```bash
./mvnw test -Dtest=TaskTrackingSystemApplicationTests
```

### Generate test coverage report

```bash
./mvnw clean test jacoco:report
```

## Contact

For questions, suggestions, or contributions, please reach out:

### Project Maintainers

- **Organization**: Airtribe
- **Email**: support@airtribe.io
- **Website**: https://www.airtribe.io

### Development Team

- **Lead Developer**: [Your Name]
  - Email: developer@airtribe.io
  - GitHub: [@yourusername](https://github.com/yourusername)

### Support Channels

- **GitHub Issues**: [Report a bug or request a feature](https://github.com/airtribe/task_tracking_system/issues)
- **Email Support**: techsupport@airtribe.io
- **Community Forum**: https://community.airtribe.io
- **Slack Channel**: #task-tracking-system

### Contributing

We welcome contributions! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

For major changes, please open an issue first to discuss what you would like to change

---

**Note**: This is a demo project for Spring Boot. For production deployment, ensure proper security configurations, environment-specific settings, and thorough testing.

## Acknowledgments

- Spring Boot team for the excellent framework
- Airtribe community for continuous support
- All contributors who have helped improve this project

---

Made with ❤️ by the Airtribe Team
