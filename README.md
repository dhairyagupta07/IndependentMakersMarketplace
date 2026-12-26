# Independent Makers Marketplace

A RESTful backend application built using **Spring Boot and PostgreSQL** for an online marketplace where independent makers can register their shops and list handmade products.

This project implements seller profile management, product listing management, request validation, database-level pagination, and centralized exception handling.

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
├── validation/
└── IndependentMakersMarketplaceApplication.java

src/main/resources/
└── application-example.properties
```

## Features

### Seller Profiles

- Create seller profiles.
- Retrieve all seller profiles with pagination.
- Retrieve a seller by ID.
- Replace seller information using PUT.
- Partially update seller information using PATCH.
- Search sellers using tags.
- Enforce unique contact emails at the database level.

### Product Listings

- Create product listings.
- Retrieve all products with pagination.
- Retrieve products by ID.
- Replace product information using PUT.
- Partially update product information using PATCH.
- Search products using tags with pagination.
- Retrieve products belonging to a particular seller with pagination.
- Validate seller ownership when creating or updating products.

### Additional Features

- PostgreSQL database integration.
- Automatic entity ID generation.
- Case-insensitive email and tag searches.
- Request validation using Jakarta Bean Validation.
- Custom validation for trimmed string lengths.
- Database-level pagination and ID-based sorting.
- Centralized exception handling.
- Consistent JSON error responses.
- Appropriate HTTP status codes.
- Persistent database records.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/dhairyagupta07/IndependentMakersMarketplace.git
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

`src/main/resources/application.properties`

Example configuration:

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

`http://localhost:8080`

## API Documentation

All endpoints use the base URL:

`http://localhost:8080`

### Seller Profile APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/profiles` | Create seller |
| GET | `/api/profiles` | Retrieve sellers with pagination |
| GET | `/api/profiles/{id}` | Retrieve seller by ID |
| PUT | `/api/profiles/{id}` | Replace seller |
| PATCH | `/api/profiles/{id}` | Partially update seller |
| GET | `/api/profiles/search?tag={tag}` | Search sellers by tag |

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/listings` | Create product |
| GET | `/api/listings` | Retrieve products with pagination |
| GET | `/api/listings/{id}` | Retrieve product by ID |
| PUT | `/api/listings/{id}` | Replace product |
| PATCH | `/api/listings/{id}` | Partially update product |
| GET | `/api/listings/search?tag={tag}` | Search products by tag |
| GET | `/api/listings/by-owner/{ownerId}` | Retrieve products by seller |

## Pagination

All collection endpoints support pagination through query parameters.

| Parameter | Default | Constraints |
|---|---:|---|
| `page` | 0 | Minimum 0 |
| `size` | 10 | Minimum 1, maximum 100 |

Example requests:

```http
GET /api/profiles?page=0&size=5
GET /api/listings?page=1&size=10
GET /api/profiles/search?tag=ceramics&page=0&size=5
GET /api/listings/search?tag=handmade&page=0&size=10
GET /api/listings/by-owner/1?page=0&size=5
```

### Paginated Response Format

Collection endpoints return the following structure:

```json
{
  "content": [],
  "page": 0,
  "size": 10,
  "totalElements": 0,
  "totalPages": 0,
  "first": true,
  "last": true
}
```

- `content`: Records on the requested page.
- `page`: Current zero-based page number.
- `size`: Requested page size.
- `totalElements`: Total number of matching records.
- `totalPages`: Total number of available pages.
- `first`: Whether this is the first page.
- `last`: Whether this is the last page.

An out-of-range page returns HTTP 200 with an empty `content` array and accurate pagination metadata.

Results are sorted by ID in ascending order.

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

## Request Validation

The application validates incoming requests before performing database operations.

| Field | Validation rules |
|---|---|
| Shop name | Required, 2–100 characters after trimming |
| Contact email | Required, valid email, maximum 254 characters |
| Shop description | Required, 5–1000 characters after trimming |
| Product name | Required, 2–100 characters after trimming |
| Product description | Required, 5–1000 characters after trimming |
| Tags | Required for create/replace, maximum 10 entries |
| Individual tag | Nonblank, 1–40 characters after trimming |
| Owner ID | Required and positive |

Invalid requests return HTTP 400 without modifying stored data.

## PUT vs PATCH

- **PUT:** Replaces the complete editable resource state.
- **PATCH:** Updates only the supplied fields.
- Omitted PATCH fields remain unchanged.
- Explicit `null` values for supplied required fields are rejected.
- An empty PATCH object `{}` is accepted as a no-op.
- An empty tags array `[]` clears the existing tags.
- Supplied PATCH fields are validated before updating the resource.

## Exception Handling

The application uses centralized exception handling through `@RestControllerAdvice`.

Custom exceptions include:

- `SellerProfileNotFoundException`
- `ProductNotFoundException`
- `DuplicateSellerProfileEmailException`
- `InvalidRequestException`

### Standard Error Response

All handled API errors follow a consistent structure:

```json
{
  "status": 404,
  "message": "Product not found with ID: 999999",
  "path": "/api/listings/999999",
  "errors": {}
}
```

For validation errors, the `errors` object contains the relevant field or parameter names and their messages.

### HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | Successful retrieval or update |
| 201 | Resource successfully created |
| 400 | Invalid request or validation failure |
| 404 | Requested resource or seller not found |
| 405 | HTTP method not supported |
| 409 | Duplicate seller contact email |
| 415 | Unsupported media type |
| 500 | Unexpected internal server error |

Unexpected server errors return a safe error message without exposing internal implementation details. Full exception details are logged server-side.

## Verification

The following functionality has been implemented and tested:

- Seller creation and retrieval.
- Product creation and retrieval.
- Product lookup by seller.
- Case-insensitive tag search.
- PUT and PATCH operations.
- Request validation.
- Duplicate seller email handling.
- Missing resource and owner handling.
- Database-level pagination.
- Empty search results and out-of-range pages.
- Invalid pagination parameters.
- Clearing tags through PATCH.
- Malformed JSON handling.
- Consistent global exception responses.
- Database persistence after application restart.

## Author

Developed as part of the Spring Boot Lab 03 project: Independent Makers Marketplace.
