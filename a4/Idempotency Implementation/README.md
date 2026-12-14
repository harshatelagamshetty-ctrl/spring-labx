# Idempotency Implementation in Spring Boot

## About
This project demonstrates how to implement **Idempotency** in a Spring Boot REST API.

Idempotency ensures that the same request, when sent multiple times, does not create duplicate records in the database.

For this project, I have implemented a simple bidding API where duplicate bid requests are prevented using an Idempotency Key.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- H2 Database
- ModelMapper
- Lombok
- Postman

## How It Works

1. The client sends a POST request with bid details.
2. A unique `Idempotency-Key` is passed through the request header.
3. The service checks whether the key already exists in the database.
4. If the key exists, the previously created bid is returned.
5. If the key does not exist, a new bid is created and saved along with the key.

## API Endpoint

**POST** `/api/bid`

### Request Headers

| Key | Value |
|---|---|
| Idempotency-Key | BID-12345 |
| Content-Type | application/json |

### Request Body

```json
{
  "productId": 101,
  "bidderId": 501,
  "bidAmount": 75000.00,
  "remarks": "Ready for immediate purchase"
}
```

## Expected Behaviour

- First request: Creates and saves a new bid.
- Repeated request with the same Idempotency Key: Returns the existing bid instead of creating another record.
- Request with a different Idempotency Key: Creates a new bid.

## Key Concepts
- Using `@RequestHeader` to receive the Idempotency Key.
- Checking existing records using Spring Data JPA.
- Using ModelMapper for DTO-to-Entity conversion.
- Using unique constraints to prevent duplicate Idempotency Keys.

## POSTMAN ScreenShots

Request Header with the idempotency key
<img width="954" height="272" alt="image" src="https://github.com/user-attachments/assets/8de9179f-402f-496b-a4a0-de48c428f091" />

first api call with rs:75,000
<img width="936" height="649" alt="image" src="https://github.com/user-attachments/assets/a1e47b05-9fc9-4e4a-b87c-41789b3e9a3b" />

another api call with rs:85000 after the first successful api happened already
<img width="965" height="639" alt="image" src="https://github.com/user-attachments/assets/4e62e71d-9e8c-4953-a5c7-87ff24c9b168" />

h2 database ss
<img width="1591" height="891" alt="image" src="https://github.com/user-attachments/assets/e1626c5c-9c75-4500-87db-ddad39c933a5" />




