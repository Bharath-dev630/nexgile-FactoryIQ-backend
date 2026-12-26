# Nexgile–FactoryIQ Backend

REST API for the Nexgile–FactoryIQ Manufacturing Excellence Portal. It manages
records for programs, production, quality, supply chain, after-sales and documents.

## Tech stack
Java 17, Spring Boot, Spring Data JPA, Hibernate, Maven, PostgreSQL (Neon)

## Environment variables
| Name | Purpose |
|---|---|
| DB_URL | jdbc:postgresql://HOST/DATABASE?sslmode=require |
| DB_USER | Database user |
| DB_PASSWORD | Database password |
| APP_LOGIN_USERNAME | Login username |
| APP_LOGIN_PASSWORD | Login password |
| APP_CORS_ORIGIN | Frontend address (optional for local use) |

## Run locally
Set the variables above, then run:

    mvn spring-boot:run

The API starts at http://localhost:8080

## API endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/auth/login | Check username and password |
| GET | /api/items?module=quality | List records (search, status, page) |
| GET | /api/items/summary | Counts by module and status |
| POST | /api/items | Add a record |
| PUT | /api/items/{id} | Update a record |
| DELETE | /api/items/{id} | Delete a record |

## Frontend
https://github.com/Bharath-dev630/nexgile-factoryiq-frontend

## Limitations
- The record endpoints are not secured
- No user roles

## Developer
Nalamasa Bharath
