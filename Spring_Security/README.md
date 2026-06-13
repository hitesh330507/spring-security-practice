# Spring Security Practice Project

This repository contains a practice Spring Boot application for learning Spring Security.
It demonstrates a simple security setup with user details, password encoding, authentication, and a basic protected endpoint.

## Project Overview

- Spring Boot 3.5.6
- Java 21
- Spring Security
- Spring Web
- Spring Data JPA
- PostgreSQL runtime dependency
- Lombok for reducing boilerplate code

## Key Packages

- `com.Ninja.Spring_Security.controller`
  - Contains controller classes for HTTP endpoints.
- `com.Ninja.Spring_Security.model`
  - Contains `User` and `Userprinciple` model classes.
- `com.Ninja.Spring_Security.Repository`
  - Contains the JPA repository interface for user persistence.
- `com.Ninja.Spring_Security.Securityconfig`
  - Contains the main Spring Security configuration.
- `com.Ninja.Spring_Security.Service`
  - Contains user details and password encoder service implementations.

## What You Can Learn

- How to configure Spring Security in a Spring Boot app
- How to define a custom `UserDetailsService`
- How to implement a password encoder
- How to secure endpoints with Spring Security
- How to connect Spring Data JPA to a database

## Running the Project

1. Make sure you have Java 21 installed.
2. Configure your PostgreSQL database connection in `src/main/resources/application.properties`.
3. Run the application with Maven:

```bash
./mvnw spring-boot:run
```

Or build and run the packaged jar:

```bash
./mvnw clean package
java -jar target/Spring_Security-0.0.1-SNAPSHOT.jar
```

## Notes

- This is a practice/demo repository and is intended for learning Spring Security concepts.
- If you want to use an in-memory database while learning, you can replace the PostgreSQL dependency with H2 and update the configuration accordingly.
- Review the `securityconfig` and `Myuserdetailsservice` classes to understand how authentication and authorization are wired.

## License

This project is for practice and learning purposes.
