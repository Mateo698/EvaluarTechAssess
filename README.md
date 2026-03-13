# Countries API

A Spring Boot REST API that fetches country data from the [RestCountries](https://restcountries.com/) external API, persists it in an H2 in-memory database, and exposes endpoints to manage and retrieve country information.

---

## Tech Stack

- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 In-Memory Database
- RestTemplate
- Maven
- Docker

---

## Project Structure
```
src/
├── main/
│   └── java/com/example/demo/
│       ├── controller/
│       │   └── CountryController.java
│       ├── dto/
│       │   ├── CountryResponseDto.java
│       │   └── CountrySavedResponseDto.java
│       ├── model/
│       │   └── Country.java
│       ├── repository/
│       │   └── CountryRepository.java
│       └── service/
│           └── CountryService.java
└── test/
    └── java/com/example/demo/service/
        └── CountryServiceTest.java
```

---

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- Docker (optional)

### Run Locally
```bash
./mvnw clean install
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`.

### Run with Docker
```bash
docker compose up --build
```

---

## Configuration

`src/main/resources/application.properties`
```properties
restcountries.api.base-url=https://restcountries.com/v3.1
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
```

H2 Console available at: `http://localhost:8080/h2-console`

---

## API Endpoints

### Fetch and Save Country

Fetches a country from the external API and saves it to the database.
- If the country is new, returns **201 Created**.
- If the country already exists, updates it and returns **200 OK**.
- If the country is not found in the external API, returns **404 Not Found**.
```
GET /api/countries/fetch?name={countryName}
```

**Query Parameters**

| Parameter | Type   | Required | Description          |
|-----------|--------|----------|----------------------|
| name      | String | Yes      | Name of the country  |

**Example Request**
```
GET /api/countries/fetch?name=Colombia
```

**Example Response (201 Created)**
```json
[
  {
    "id": 1,
    "commonName": "Colombia",
    "officialName": "Republic of Colombia",
    "capital": "Bogotá",
    "population": 51000000,
    "region": "Americas",
    "languages": null
  }
]
```

**Error Response (404 Not Found)**
```json
{
  "error": "Country not found: invalidcountry"
}
```

**Error Response (400 Bad Request)**
```json
{
  "error": "Country name must not be empty"
}
```

---

### Get All Countries

Returns all countries saved in the database.
```
GET /api/countries
```

**Example Response (200 OK)**
```json
[
  {
    "id": 1,
    "commonName": "Colombia",
    "officialName": "Republic of Colombia",
    "capital": "Bogotá",
    "population": 51000000,
    "region": "Americas",
    "languages": null
  }
]
```

---

### Get Country by ID

Returns a specific country by its database ID. Returns **404 Not Found** if it does not exist.
```
GET /api/countries/{id}
```

**Path Parameters**

| Parameter | Type | Required | Description          |
|-----------|------|----------|----------------------|
| id        | Long | Yes      | Database ID of the country |

**Example Request**
```
GET /api/countries/1
```

**Example Response (200 OK)**
```json
{
  "id": 1,
  "commonName": "Colombia",
  "officialName": "Republic of Colombia",
  "capital": "Bogotá",
  "population": 51000000,
  "region": "Americas",
  "languages": null
}
```

**Error Response (404 Not Found)**
```json
{
  "error": "Country not found with id: 1"
}
```

---

## Running Tests
```bash
./mvnw test
```

---

## Notes

- The H2 database is in-memory, so all data is lost when the application restarts.
- Languages are fetched from the external API but not persisted in the database.
- The external API used is [RestCountries v3.1](https://restcountries.com/v3.1).
