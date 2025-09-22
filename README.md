# Car Registration Demo

Spring Boot application for managing car registrations with user accounts.

## Requirements

- Java 21
- No external dependencies

## Running

```bash
./gradlew bootRun
```

Application starts on `http://localhost:8080`

## Web Interface

- `/` - Main page
- `/account` - Create account
- `/register` - Register car & check registration
- `/statistics` - View statistics
- `/help` - API documentation

## REST API

### Create Account
```
POST /account
{"accountId": "user@example.com"}
```

### Register Car
```
POST /register
Authorization: user@example.com
{"registrationCode": "ABC123", "validUntil": "2025-12-31"}
```

### Check Registration
```
GET /registration/ABC123
```

### Get Statistics
```
GET /statistics/accountId
Authorization: user@example.com
```

## Database

H2 console available at `/h2-console`
- JDBC URL: `jdbc:h2:mem:demo`
- Username: `sa`
- Password: (empty)

## Technology Stack

- Spring Boot 3.x
- H2 Database (embedded)
- Thymeleaf
- Bean Validation
