# Global Exception Handling in Spring Boot
(Global Exception Handler Class)

## Overview
This project demonstrates centralized exception handling in Spring Boot using `@RestControllerAdvice` and `@ExceptionHandler`.

Instead of handling exceptions separately in every controller, all application exceptions are managed through a single global exception handler.

## Concepts Covered

- `@RestControllerAdvice` – Handles exceptions globally across controllers.
- `@ExceptionHandler` – Handles specific exception types.
- Custom Exceptions – Creating application-specific exceptions by extending `RuntimeException`.
- `ResponseEntity` – Returning appropriate HTTP status codes and error messages.

## Custom Exceptions

| Exception | Purpose | HTTP Status |
|---|---|---|
| `ResourceNotFoundException` | Requested resource does not exist | 404 NOT FOUND |
| `DuplicateResource` | Resource already exists | 409 CONFLICT |
| `AuctionClosedException` | Bidding is attempted on a closed auction | 409 CONFLICT |

## Project Structure

```text
exceptions/
│
├── AuctionClosedException.java
├── DuplicateResource.java
├── ResourceNotFoundException.java
└── MyGlobalExceptionHandler.java
```

## How It Works

1. An exception is thrown from the application.
2. The exception propagates through the call stack.
3. Spring identifies the appropriate exception handler.
4. `MyGlobalExceptionHandler` handles the exception.
5. A meaningful error message and HTTP status code are returned to the client.

## Postman Testing

The following screenshots demonstrate the exception-handling mechanism and the corresponding HTTP responses for different scenarios.

### 1. Resource Not Found – 404 NOT FOUND
<img width="1005" height="665" alt="image" src="https://github.com/user-attachments/assets/11be8e83-81dd-4403-9fb6-823010e84bf8" />


### 2. Duplicate Resource – 409 CONFLICT
<img width="907" height="608" alt="image" src="https://github.com/user-attachments/assets/6d8c8103-52fb-44f5-84ea-3c3849a1954e" />


### 3. Auction Closed – 409 CONFLICT
<img width="984" height="636" alt="image" src="https://github.com/user-attachments/assets/5fa43733-ad16-4d56-bdb4-22b856413806" />


