# Independent Makers Marketplace

A RESTful backend application built using Spring Boot and PostgreSQL for an online marketplace where independent makers can register their shops and list handmade products.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Jakarta Bean Validation
- REST APIs

## Project Structure

```text
src/main/java/edu/sst/independentmakersmarketplace/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
├── service/
└── IndependentMakersMarketplaceApplication.java

src/main/resources/
└── application-example.properties
```

## Features

### Seller Profiles
- Create seller profiles.
- Retrieve all seller profiles.
- Retrieve a seller by ID.
- Replace seller information using PUT.
- Partially update seller information using PATCH.
- Search sellers using tags.
- Prevent duplicate contact emails.

### Product Listings
- Create product listings.
- Retrieve all products.
- Retrieve products by ID.
- Replace product information using PUT.
- Partially update product information using PATCH.
- Search products using tags.
- Retrieve products belonging to a particular seller.
- Validate seller ownership when creating or updating products.

### Additional Features
- PostgreSQL database integration.
- Automatic entity ID generation.
- Case-insensitive email and tag searches.
- Request validation.
- Centralized exception handling.
- Appropriate HTTP status codes.
- Persistent database records.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/dhairyagupta07/IndependentMakersMarketplace
cd IndependentMakersMarketplace
```

### 2. Create the PostgreSQL database

Make sure PostgreSQL is installed and running.

Create a database named:

```sql
CREATE DATABASE independent_makers_marketplace;
```

### 3. Configure application properties

The repository includes an example configuration file:

`src/main/resources/application-example.properties`

Copy this file and rename the copy to:

`application.properties`

The example configuration:

```properties
spring.application.name=independent-makers-marketplace

spring.datasource.url=jdbc:postgresql://localhost:5432/independent_makers_marketplace
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Configure your PostgreSQL credentials using environment variables.

**Windows PowerShell:**

```powershell
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="your_postgres_password"
```

Do not commit your actual `application.properties` file or database credentials to GitHub.

### 4. Run the application

Using the Maven wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## API Documentation

### Seller Profile APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/profiles` | Create seller |
| GET | `/api/profiles` | Retrieve all sellers |
| GET | `/api/profiles/{id}` | Retrieve seller by ID |
| PUT | `/api/profiles/{id}` | Replace seller |
| PATCH | `/api/profiles/{id}` | Partially update seller |
| GET | `/api/profiles/search?tag={tag}` | Search sellers by tag |

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/listings` | Create product |
| GET | `/api/listings` | Retrieve all products |
| GET | `/api/listings/{id}` | Retrieve product by ID |
| PUT | `/api/listings/{id}` | Replace product |
| PATCH | `/api/listings/{id}` | Partially update product |
| GET | `/api/listings/search?tag={tag}` | Search products by tag |
| GET | `/api/listings/by-owner/{ownerId}` | Retrieve products by seller |

## Example Requests

### Create a Seller

`POST /api/profiles`

```json
{
  "shopName": "Crafty Corner",
  "contactEmail": "crafty@example.com",
  "shopDescription": "Handmade crafts and wooden decorations.",
  "tags": ["woodwork", "handmade", "decoration"]
}
```

### Create a Product

`POST /api/listings`

```json
{
  "productName": "Handmade Wooden Clock",
  "description": "A handcrafted wooden wall clock.",
  "tags": ["woodwork", "handmade"],
  "ownerId": 1
}
```

## PUT vs PATCH

- **PUT:** Replaces the complete editable resource state.
- **PATCH:** Updates only the supplied non-null fields.
- For PATCH requests, null or omitted fields are treated as unchanged.
- An empty tags array clears the existing tags.
- PATCH requests validate supplied non-null fields.

## HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | Successful retrieval or update |
| 201 | Resource successfully created |
| 400 | Invalid request or validation failure |
| 404 | Requested resource or seller not found |
| 409 | Duplicate seller contact email |

## Verification

The following operations were tested:

- Seller creation and retrieval.
- Product creation and retrieval.
- Product lookup by seller.
- Case-insensitive tag search.
- PUT and PATCH operations.
- Invalid request validation.
- Duplicate seller email handling.
- Missing resource and owner handling.
- Empty search results.
- Clearing tags through PATCH.
- Database persistence after application restart.

## Author

Developed as part of the Spring Boot Lab 02 project: Independent Makers Marketplace.