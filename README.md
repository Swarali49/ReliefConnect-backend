# ReliefConnect Backend

This is the backend of the ReliefConnect project built using Spring Boot and MySQL.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## Database
Database name: `reliefconnect_db`

## Setup Steps

1. Open MySQL Workbench.
2. Create the database:
   ```sql
   CREATE DATABASE reliefconnect_db;
   ```
3. Open the project in Eclipse.
4. Go to:
   `src/main/resources/application.properties`
5. Update MySQL username and password.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/reliefconnect_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
server.port=8080
```

## How to Run

1. Open the project in Eclipse.
2. Run as **Spring Boot App**.
3. Backend starts on:
   `http://localhost:8080`

## API Endpoints

### User APIs
- `GET /api/users`
- `POST /api/users`

Sample user JSON:

```json
{
  "name": "Test Donor",
  "email": "donor1@example.com",
  "role": "DONOR"
}
```

### Donation APIs
- `GET /api/donations`
- `POST /api/donations`
- `GET /api/donations/active`

Sample donation JSON:

```json
{
  "itemName": "Rice Bags",
  "quantity": 10,
  "category": "Food",
  "donorName": "Test Donor"
}
```

## Tested Using
- Postman
- MySQL Workbench

## Project Status
Backend is connected successfully to MySQL and data is stored in `reliefconnect_db`.