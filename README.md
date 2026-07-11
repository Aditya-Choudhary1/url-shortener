# URL Shortener

A RESTful backend service built with Spring Boot that converts long URLs into short, unique codes and redirects users to the original URL when the short link is visited.

## Features

- Generate a short, unique code for any long URL
- Redirect from short code to original URL using standard HTTP 302 redirects
- Input validation on incoming requests (rejects empty/blank URLs)
- Unique constraint on short codes at the database level to prevent collisions
- Centralized exception handling with clean, structured JSON error responses
- Layered architecture (Controller → Service → Repository) with a Service interface + implementation for loose coupling

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot
- **Data Access:** Spring Data JPA (Hibernate)
- **Database:** MySQL
- **Build Tool:** Maven
- **Other:** Lombok, Jakarta Bean Validation

## Architecture

```
Controller  →  Service (interface + implementation)  →  Repository  →  MySQL
```

- **Controller** — exposes REST endpoints, handles HTTP request/response
- **Service** — contains business logic (short code generation, lookup)
- **Repository** — Spring Data JPA interface for database access
- **DTOs** — used for request payloads to decouple API contracts from the database entity
- **Global Exception Handler** — `@ControllerAdvice` centralizes error handling across the app

## API Endpoints

### Create a short URL
```
POST /api/urls/shorten
Content-Type: application/json

{
    "originalUrl": "https://www.example.com/some/very/long/path"
}
```

**Response (200 OK):**
```
http://localhost:8080/aZ3xQ9
```

**Validation error (400 Bad Request):** returned if `originalUrl` is blank or missing.

### Redirect to original URL
```
GET /{shortCode}
```

Redirects (HTTP 302) to the original long URL if the short code exists.

**Not found (404 Not Found):**
```json
{
    "error": "URL not found for code: xyz123"
}
```

## Getting Started

### Prerequisites
- Java 17
- Maven
- MySQL Server running locally

### Setup

1. Clone the repository
2. Create a MySQL database:
   ```sql
   CREATE DATABASE urlshortener;
   ```
3. Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/urlshortener
   spring.datasource.username=root
   spring.datasource.password=YOUR_PASSWORD
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```
4. Run the application:
   ```
   mvn spring-boot:run
   ```
5. The app will start on `http://localhost:8080`

### Testing with Postman

- Use **POST** `http://localhost:8080/api/urls/shorten` with a raw JSON body to create a short URL
- Use **GET** on the returned short URL (or paste it in a browser) to test the redirect

## Design Notes

- Short codes are 6 characters long, drawn from a 62-character alphabet (A–Z, a–z, 0–9), giving ~56 billion possible combinations — sufficient for a project of this scale.
- `SecureRandom` is used for code generation instead of `Random`, for less predictable output.
- The database enforces uniqueness on `shortCode` via a unique constraint. A future improvement would be to check for collisions before saving and retry generation on the rare chance of a clash.

## Possible Future Improvements

- Pagination and listing of all shortened URLs
- Expiry dates for short URLs
- Click analytics (track number of redirects per short URL)
- JWT-based authentication for per-user URL management
- Swagger/OpenAPI documentation