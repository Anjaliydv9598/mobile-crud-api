# Mobile CRUD API

A simple Spring Boot REST API project for performing CRUD operations on Mobile data using PostgreSQL database and Spring Data JPA.

## Features

* Add Mobile
* View Mobile Details
* Update Mobile
* Delete Mobile
* REST API using Spring Boot
* Database connectivity with PostgreSQL
* JPA & Hibernate integration

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven
* Lombok
* Postman

## Project Structure

* Controller Layer
* Service Layer
* Repository Layer
* Entity Layer

## API Endpoint Example

### Save Mobile

POST /api/mobile

### Sample JSON

```json
{
  "id":"101",
  "name":"iPhone 15",
  "brand":"Apple",
  "model":"Pro",
  "color":"Black",
  "battery":4500,
  "ram":8,
  "storage":256,
  "price":120000
}
```

## Database Configuration

Configure PostgreSQL in `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/mobilepm
spring.datasource.username=postgres
spring.datasource.password=yourpassword
```

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Configure PostgreSQL database
4. Run the Spring Boot application
5. Test APIs using Postman

## Author

Anjali Yadav

