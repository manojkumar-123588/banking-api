# Banking Management REST API

A Spring Boot REST API for managing bank accounts and customers, built with a layered architecture (Controller–Service–Repository–Entity) and PostgreSQL for persistent storage.

## Features

- Customer management (create, view, update, delete)
- Account management (create, view, update, delete)
- RESTful endpoints for banking operations
- Layered architecture with clean separation of concerns

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot, Spring MVC
- **ORM:** Hibernate, Spring Data JPA
- **Database:** PostgreSQL
- **Build Tool:** Maven

## Project Structure

```
com.bank
├── controller
│   ├── AccountController.java
│   ├── CustomerController.java
│   └── HomeController.java
├── entity
│   ├── Account.java
│   └── Customer.java
├── repository
│   ├── AccountRepository.java
│   └── CustomerRepository.java
└── service
```

## Architecture

The project follows a standard layered architecture:

```
Controller  →  Service  →  Repository  →  Entity
```

- **Controller layer** – handles incoming HTTP requests and responses (Account, Customer, Home)
- **Service layer** – contains business logic
- **Repository layer** – interfaces with the database using Spring Data JPA (Account, Customer)
- **Entity layer** – JPA entity models mapped to database tables (Account, Customer)

## How to Run

1. Clone the repository
   ```bash
   git clone https://github.com/manojkumar-123588/banking-api.git
   ```
2. Import as an **Existing Maven Project** in Eclipse/STS
3. Configure your PostgreSQL database credentials in `src/main/resources/application.properties`
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```
   Or in STS: right-click the project → **Run As → Spring Boot App**
5. Test endpoints using Postman at `http://localhost:8080`

## Author

**Manoj Kumar Royal**
[GitHub](https://github.com/manojkumar-123588) · [LinkedIn](https://linkedin.com/in/manoj-kumar-royal-88447a385)
