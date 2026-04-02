# Finance Dashboard Backend

Spring Boot 3 + Java 17 + MySQL backend for finance data processing with JWT auth and role-based access control.

## Tech Stack
- Java 17, Spring Boot 3.2.5
- Spring Security + JWT (jjwt 0.11.5)
- Spring Data JPA + MySQL
- Swagger/OpenAPI (springdoc 2.5.0)
- Bucket4j rate limiting
- Lombok, Maven

## Setup

### 1. Database
```sql
CREATE DATABASE finance_dashboard;
```

### 2. Configure
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 3. Run
```bash
mvn spring-boot:run
```

### 4. Docker
```bash
docker build -t finance-dashboard .
docker run -p 8080:8080 finance-dashboard
```

## API Docs
Swagger UI: http://localhost:8080/swagger-ui.html

## Roles & Access

| Endpoint                  | VIEWER | ANALYST | ADMIN |
|---------------------------|--------|---------|-------|
| GET /api/records/**       | ✅     | ✅      | ✅    |
| POST/PUT/DELETE /records  | ❌     | ✅      | ✅    |
| GET /api/dashboard/**     | ❌     | ✅      | ✅    |
| /api/users/**             | ❌     | ❌      | ✅    |

## Endpoints

### Auth
| Method | URL                  | Description     |
|--------|----------------------|-----------------|
| POST   | /api/auth/register   | Register user   |
| POST   | /api/auth/login      | Login + JWT     |

### Users (ADMIN only)
| Method | URL                        | Description        |
|--------|----------------------------|--------------------|
| POST   | /api/users                 | Create user        |
| GET    | /api/users                 | Get all users      |
| GET    | /api/users/{id}            | Get user by ID     |
| PUT    | /api/users/{id}            | Update user        |
| PATCH  | /api/users/{id}/activate   | Activate user      |
| PATCH  | /api/users/{id}/deactivate | Deactivate user    |
| DELETE | /api/users/{id}            | Delete user        |

### Financial Records
| Method | URL                  | Description                        |
|--------|----------------------|------------------------------------|
| POST   | /api/records         | Create record (ANALYST/ADMIN)      |
| GET    | /api/records         | Get all (paginated + filtered)     |
| GET    | /api/records/{id}    | Get by ID                          |
| PUT    | /api/records/{id}    | Update (ANALYST/ADMIN)             |
| DELETE | /api/records/{id}    | Soft delete (ANALYST/ADMIN)        |

#### Query Params for GET /api/records
- `type` — INCOME or EXPENSE
- `category` — filter by category
- `startDate` / `endDate` — ISO date (yyyy-MM-dd)
- `search` — search in description
- `page`, `size`, `sort`

### Dashboard (ANALYST/ADMIN)
| Method | URL                      | Description          |
|--------|--------------------------|----------------------|
| GET    | /api/dashboard/summary   | Full dashboard data  |

## Rate Limiting
60 requests/minute per IP address.

## JWT Usage
Include token in header:
```
Authorization: Bearer <token>
```
## Assumptions
- MySQL is available locally on default port 3306
- Default server port is 8080
- JWT token must be sent for all protected APIs
- Soft delete is used to preserve historical financial data

## Tradeoffs Considered
- MySQL chosen over in-memory databases for persistent storage
- Soft delete used instead of hard delete for audit/history retention
- Role-based authorization enforced at backend layer using Spring Security
