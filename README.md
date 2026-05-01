# TripLog

A travel destination and trip experience tracker built as a Spring Boot 4 project with an MVC interface and a REST API.

## Technologies

| Component | Version |
|---|---|
| Java | 25 |
| Spring Boot | 4.0.5 |
| Spring MVC / Spring Security | 7.x |
| Thymeleaf | 3.x |
| Spring Data JPA / Hibernate | 7.x |
| H2 (in-memory) | runtime |
| Auth0 Java JWT | 4.4.0 |
| springdoc-openapi | 3.0.0 |

## Running the Project in IntelliJ IDEA

1. **Open the project:** `File → Open` → select the `triplog` folder
2. **SDK:** `File → Project Structure → SDK` → set to **Java 25**
3. **Maven:** IntelliJ will automatically download dependencies; if not, run **Reload Maven Project**
4. **Run:** `TriplogApplication.java` → right-click → *Run*
5. **Access:** [http://localhost:8080](http://localhost:8080)

## Default User Accounts (in-memory H2)

| Username | Password | Role |
|---|---|---|
| `admin` | `admin123` | ADMIN — full management |
| `user` | `user123` | USER — read and search only |

## MVC Interface

| URL | Description | Access |
|---|---|---|
| `/` | Redirect to `/trips` | — |
| `/auth/login` | Login form | Public |
| `/auth/register` | Registration form | Public |
| `/trips` | Browse and search trips | USER + ADMIN |
| `/trips/{id}` | Trip details | USER + ADMIN |
| `/trips/new` | Log new trip form | ADMIN |
| `/trips/edit/{id}` | Edit trip form | ADMIN |
| `/trips/delete/{id}` | Delete trip (POST) | ADMIN |

## REST API

Base URL: `/api`

### Authentication

| Method | URL | Description |
|---|---|---|
| `POST` | `/api/auth/login` | Login — returns access + refresh token |
| `POST` | `/api/auth/register` | Register a new user account |
| `POST` | `/api/auth/refresh` | Obtain a new access token |
| `POST` | `/api/auth/logout` | Revoke the refresh token |

### Trips (requires Bearer token)

| Method | URL | Description | Role |
|---|---|---|---|
| `GET` | `/api/trips` | All trips | USER + ADMIN |
| `GET` | `/api/trips/{id}` | Single trip | USER + ADMIN |
| `GET` | `/api/trips/search` | Search (`query`, `type`, `status`, `continent`) | USER + ADMIN |
| `POST` | `/api/trips` | Log new trip | ADMIN |
| `PUT` | `/api/trips/{id}` | Update trip | ADMIN |
| `DELETE` | `/api/trips/{id}` | Delete trip | ADMIN |

### Example: Login and API Usage

```bash
# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Fetch trips using the access token
curl http://localhost:8080/api/trips \
  -H "Authorization: Bearer <access_token>"
```

## Swagger UI

Available at: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

1. Call `POST /api/auth/login` with `admin` / `admin123`
2. Copy the `accessToken` from the response
3. Click **Authorize** (top right) → paste the token
4. Use any of the secured endpoints

## H2 Console

URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:triplogdb` |
| Username | `sa` |
| Password | *(leave blank)* |

## Project Structure

```
src/main/java/hr/algebra/triplog/
├── TriplogApplication.java
├── config/
│   ├── DataInitializer.java        # 10 sample trips on startup
│   ├── OpenApiConfig.java          # Swagger / OpenAPI configuration
│   └── SecurityConfig.java         # Two filter chains (API + MVC)
├── controller/
│   ├── mvc/
│   │   ├── AuthMvcController.java
│   │   ├── HomeController.java
│   │   └── TripMvcController.java
│   └── rest/
│       ├── AuthRestController.java
│       └── TripRestController.java
├── dto/
│   ├── Dto.java                    # Login/Register/Token records
│   └── TripDto.java                # Java record
├── entity/
│   ├── RefreshToken.java
│   ├── Trip.java
│   └── User.java                   # Implements UserDetails
├── enums/
│   ├── Role.java
│   ├── TripStatus.java
│   └── TripType.java
├── repository/
│   ├── RefreshTokenRepository.java
│   ├── TripRepository.java
│   └── UserRepository.java
├── security/
│   ├── JwtAuthFilter.java
│   ├── JwtService.java
│   └── UserDetailsServiceImpl.java
└── service/
    ├── AuthService.java
    ├── RefreshTokenService.java
    └── TripService.java
```
