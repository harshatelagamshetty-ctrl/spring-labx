# Spring Boot Pagination

A simple Spring Boot application demonstrating pagination and sorting using **Spring Data JPA**.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## Concepts Covered

- `Pageable` – Defines pagination requirements.
- `PageRequest` – Creates pagination requests.
- `Page<T>` – Holds paginated results and metadata.
- `JpaRepository` – Provides built-in pagination support.
- `Sort` – Supports ascending and descending sorting.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products?page=0&size=5` | Retrieve paginated products |
| GET | `/api/products?page=1&size=5` | Retrieve the next page |
| GET | `/api/products?page=0&size=5&sortBy=price&direction=asc` | Pagination with sorting |

## How Pagination Works

1. Controller receives page number and page size.
2. Service creates a `Pageable` object using `PageRequest`.
3. Repository executes the paginated query.
4. Database returns the requested records.
5. Repository returns a `Page<T>` containing records and pagination metadata.

## Key Takeaway

**Pageable = Request | Page<T> = Response**
**POSTMAN SCREENSHOTS**
<img width="1212" height="723" alt="image" src="https://github.com/user-attachments/assets/a09bcc4b-5498-445b-af9d-d3c2cb4452c6" />

<img width="361" height="454" alt="image" src="https://github.com/user-attachments/assets/32648755-4485-4b6b-8b50-658ac702897b" />



Pagination improves application performance by retrieving records in smaller, manageable chunks instead of fetching all records at once.
