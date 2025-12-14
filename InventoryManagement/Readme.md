# Inventory Management API

A Spring Boot REST API to manage **Products** and **Categories**, with proper validation, DTO mapping, and global exception handling.

---

## Project Description / Features

- CRUD operations for **Products** and **Categories**
- DTO-based responses to avoid exposing entity objects
- Validation for fields using Bean Validation:
    - `@NotBlank`, `@Positive`, `@Min`, `@NotNull`
- Custom exceptions:
    - `CategoryNotFound`
    - `ProductNotFound`
    - `DuplicateName`
- Global exception handling with `@ControllerAdvice`
- Product listing supports optional filters: `categoryId`, `minPrice`, `maxPrice`
- H2 in-memory database for development/testing

---

## Setup / Prerequisites

- Java 17+
- Maven
- IDE (IntelliJ / Eclipse) 
- Optional: Postman for testing

---

## Installation / Steps to Run

1. Clone the repository:

    git clone <your-repo-url>
    cd InventoryManagement

2. Build and run the Application:

    using run icon or
    command mvn spring-boot:run

3. Acces API at

    http://localhost:8080/


## API ENDPOINTS ##


### Category

| Method | Endpoint             | Description           |
|--------|----------------------|-----------------------|
| POST   | /api/categories      | Create new category   |
| GET    | /api/categories/{id} | Get category by ID    |
| GET    | /api/categories      | List all categories   |
| DELETE | /api/categories/{id} | Delete category by ID |

**Sample Request (Create Category)**

```json
POST /api/categories
Content-Type: application/json

{
  "name": "Electronics",
  "description": "Electronic Gadgets"
}

```


### Products

| Method | Endpoint            | Description                              |
|--------|---------------------|------------------------------------------|
| POST   | /api/products       | Create new product                       |
| GET    | /api/products/{id}  | Get product by ID                        |
| GET    | /api/products       | List all products(with optional filters) |
| PUT    | /api/products/{id}  | Updates product by ID                    |
| DELETE | /api/products/{id}  | Delete product by ID                     |

Optional Filters for Listing

- categoryId - filters by categoryId
- minPrice   - filters by minPrice
- maxPrice   - filters by maxPrice

**Sample Request (Create Product)**

```json
POST /api/products
Content-Type: application/json

{
  "name": "Smartphone",
  "price": 500.0,
  "quantity": 10,
  "categoryId": 1
}
```
**Sample Response**
```json

GET /api/products?categoryId=1&minPrice=100&maxPrice=1000 

[
  {
    "id": 1,
    "name": "Smartphone",
    "price": 500.0,
    "quantity": 10,
    "categoryId": 1,
    "categoryName": "Electronics",
    "createdAt": "2025-12-14T10:15:30",
    "updatedAt": "2025-12-14T10:15:30"
  },
  {
    "id": 2,
    "name": "Laptop",
    "price": 1200.0,
    "quantity": 5,
    "categoryId": 1,
    "categoryName": "Electronics",
    "createdAt": "2025-12-14T10:20:00",
    "updatedAt": "2025-12-14T10:20:00"
  }
]
```

## Validation Rules

- **Category**
    - `name` → must be unique and **not blank** (`@NotBlank`, `@Column(unique = true)`)

- **Product**
    - `name` → must be **unique** (`@Column(unique = true)`)
    - `price` → must be **greater than 0** (`@Positive`)
    - `quantity` → must be **0 or positive integer** (`@Min(0)`)
    - `categoryId` → must **exist in Category table** before assigning

**Sample Invalid Request (Product)**

```json
POST /api/products
Content-Type: application/json

{
  "name": "",
  "price": -100.0,
  "quantity": -5,
  "categoryId": 99
}
```

## Exception Handling

This API implements **global exception handling** using `@ControllerAdvice` to provide consistent error responses for both validation and business logic errors.

---

### Custom Exceptions

| Exception          | When it occurs                                                              | Sample Message                 |
|--------------------|-----------------------------------------------------------------------------|--------------------------------|
| `CategoryNotFound` | When a requested category ID does not exist                                 | "No category exists for id: X" |
| `ProductNotFound`  | When a requested product ID does not exist                                  | "No product exists for id: X"  |
| `DuplicateName`    | When trying to create a Product or Category with a name that already exists | "Name already exists: X"       |

---

### Validation Exceptions

- **MethodArgumentNotValidException** → occurs for invalid `@RequestBody` DTO fields annotated with `@NotBlank`, `@Positive`, `@Min`, etc.
- **ConstraintViolationException** → occurs for invalid `@RequestParam` or `@PathVariable` annotated with validation constraints.

**Example: Invalid Product Request**

```json
POST /api/products
Content-Type: application/json

{
  "name": "",
  "price": -100.0,
  "quantity": -5,
  "categoryId": 99
}

{
  "timestamp": "2025-12-14T10:15:30",
  "path": "/api/products",
  "errors": {
    "name": "must not be blank",
    "price": "must be greater than 0",
    "quantity": "must be positive",
    "categoryId": "No category exists for id: 99"
  }
}
```

## H2 Database

- This project uses an **in-memory H2 database** for development and testing.
- The database resets on each application restart.
- No external database setup is required.
- H2 console is enabled for inspection and debugging.


**JDBC Configuration:**

- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** *(leave blank)*

**Notes:**

- Tables created automatically by JPA/Hibernate: `category`, `product`
- Useful for testing API endpoints without external DB setup
- For production, switch to MySQL or another persistent database

---

## Project Structure

The project follows a **layered architecture** for clarity and maintainability:

Project is divided into 6 packages

**Highlights:**

- **Controller:** Handles HTTP requests and responses using DTOs
- **Service:** Contains business logic and validations
- **Repository:** Database interactions via Spring Data JPA
- **Entity:** Maps to database tables
- **DTO:** Encapsulates data for requests/responses
- **Exception:** Handles both validation and business exceptions globally

This structure ensures **separation of concerns**, **clean code**, and **easy maintainability**.


## Notes

- All endpoints return **JSON responses**.
- Validation errors and custom exceptions are **handled globally**.
- H2 database is for **development/testing only**; switch to a persistent DB for production.
- DTOs are used in controllers to prevent exposing entity objects directly.

