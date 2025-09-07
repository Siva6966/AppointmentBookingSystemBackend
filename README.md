# Appointment Booking Backend (Java 8 + Spring Boot) — Author: Cva

## Run
cd backend
mvn spring-boot:run

Endpoints:
- GET /api/providers
- GET /api/slots/provider/{providerId}
- GET /api/appointments
- POST /api/appointments/book  body: Appointment JSON

H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:apptdb)
