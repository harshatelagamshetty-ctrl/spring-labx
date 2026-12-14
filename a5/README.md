# Min Bid Increment Validator

A Spring Boot application that implements a custom validation mechanism for an online bidding system.

Users can register auction listings and place bids. Every new bid must be at least ₹50 higher than the current highest bid (or the reserve price if no bids have been placed).

## Features

- Register auction listings with product details and reserve prices.
- Place bids against registered listings.
- Validate listing existence before accepting bids.
- Enforce a minimum bid increment of ₹50.
- Automatically update the current highest bid after a successful bid.
- Use custom class-level validation with Jakarta Bean Validation.

## Tech Stack

Java | Spring Boot | Spring Data JPA | H2 Database | ModelMapper | Lombok | Jakarta Validation

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/listings` | Register an auction listing |
| POST | `/api/bids` | Place a bid |

## How Bid Validation Works

1. Fetch the auction listing using the provided listing ID.
2. Retrieve the current highest bid. If no bid exists, use the reserve price.
3. Calculate the difference between the requested bid and the current bid.
4. Accept the bid only if the difference is at least ₹50.
5. Save the bid and update the listing's highest bid.

## Custom Validation

Implemented using:

- `@MinBidIncrement` – Custom validation annotation.
- `ConstraintValidator` – Contains the validation logic.
- `@Valid` – Triggers validation in the controller.

## Project Structure

```text
src/main/java/com/example/MinBidIncrement_Validator/
│
├── config/
├── controller/
├── customAnnotation/
├── entity/
├── payload/
├── repository/
└── service/
```

## Database

Uses H2 in-memory database for storing auction listings and bids.

#POSTMAN ss
<img width="1482" height="1062" alt="image" src="https://github.com/user-attachments/assets/cb7807fa-b8e4-48b5-b688-656fef55796d" />

<img width="978" height="743" alt="image" src="https://github.com/user-attachments/assets/1053b04d-94b0-41fb-9a32-e25172ad73c6" />

<img width="987" height="573" alt="image" src="https://github.com/user-attachments/assets/41136746-60ed-4364-bbc6-88f7eab312d3" />


