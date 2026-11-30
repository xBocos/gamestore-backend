# GameStore Backend REST API

RESTful backend application built with **Java 17**, **Spring Boot 4.2.0**, **Spring Security (JWT)**, **Spring Data JPA**, and **PostgreSQL** for managing a video game store inventory and transactional master-detail sales.

## Tech Stack
- **Java 17** & **Spring Boot 4.2.0**
- **Spring Data JPA** & **PostgreSQL**
- **Spring Security** & **JJWT (0.12.6)** (Stateless JWT + BCrypt)
- **SpringDoc OpenAPI 3** (Swagger UI)
- **Bean Validation** & **Lombok**

## Project Architecture
```text
src/main/java/com/gamestore/gamestore_backend/
├── config/       # OpenAPI / Swagger Bearer JWT configuration
├── controller/   # REST endpoints (/auth, /api/consoles, /api/games, /api/sales)
├── entity/       # JPA entities (User, Console, Game, Sale, SaleDetail)
├── exception/    # Global @RestControllerAdvice exception handling
├── repository/   # Spring Data JPA repositories
├── security/     # JwtUtil, JwtFilter, and SecurityConfig
└── service/      # Business logic & @Transactional sales processing