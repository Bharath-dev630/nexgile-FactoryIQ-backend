# Nexgile–FactoryIQ Manufacturing Excellence Portal

A full-stack web app for tracking manufacturing records across programs,
production, quality, supply chain, after-sales and documents.

## Features
- Login page
- Dashboard with record counts by module and status
- Add, edit and delete records
- Search by title, filter by status, pagination
- Responsive design with a colour for each page

## Tech stack
- Frontend: React, Vite, React Router, Axios, CSS
- Backend: Java 17, Spring Boot, Spring Data JPA, Maven
- Database: PostgreSQL (Neon)

## Environment variables (backend)
| Name | Purpose |
|---|---|
| DB_URL | jdbc:postgresql://HOST/DATABASE?sslmode=require |
| DB_USER | Database user |
| DB_PASSWORD | Database password |
| APP_LOGIN_USERNAME | Login username |
| APP_LOGIN_PASSWORD | Login password |
| APP_CORS_ORIGIN | Frontend address (optional for local use) |

## Run locally
Backend: set the variables above, then

    cd Project-Backend
    mvn spring-boot:run

Frontend:

    cd Project-Frontend
    npm install
    npm run dev

Open http://localhost:5173

## Limitations
- The login protects the screens only; the data APIs are not secured
- No user roles
- Charts, approval workflows, file uploads and notifications are not built yet

## Developer
Nalamasa Bharath
