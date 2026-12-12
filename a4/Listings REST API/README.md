# Listings REST API

A small Spring Boot project that lets you create and fetch crop listings through a REST API. Data is stored in memory, so it resets every time the app restarts.

## Tech used

- Java 17+
- Spring Boot (Spring Web + Validation)
- Maven
- Lombok (less boilerplate)
- ModelMapper (converts request objects to response objects)

## Project structure

```
src/main/java/com/example/spring/restAPIs
├── Application.java          // starts the app
├── config/AppConfig.java     // creates the ModelMapper bean
├── controller/ListingController.java   // REST endpoints
├── service/ListingService.java         // business logic + in-memory list
├── dto/request/ListingRequest.java     // data coming in
├── dto/response/ListingResponse.java   // data going out
└── exceptions/ResourceNotFoundException.java   // custom exception
```

## How it works

1. A client sends a request to the **controller**.
2. The controller passes it to the **service**.
3. The service stores or finds the listing in a list, and uses **ModelMapper** to turn a `ListingRequest` into a `ListingResponse`.
4. The result goes back to the client as JSON.

## Run the project

```
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

## Endpoints

Base path: `/rest/api`

| Method | URL | What it does |
|--------|-----|--------------|
| POST | `/rest/api/listings` | Create a listing |
| GET | `/rest/api/listings` | Get all listings |
| GET | `/rest/api/listings/{id}` | Get one listing by its `cropLotId` |

### Request body (POST)

```json
{
  "name": "maize",
  "cropLotId": 3,
  "reservePrice": 120
}
```

### Validation rules

| Field | Rule |
|-------|------|
| `name` | must not be blank |
| `cropLotId` | must not be null |
| `reservePrice` | must not be null |

A request that breaks these rules is rejected with `400 Bad Request`.

### Response body

```json
{
  "name": "maize",
  "cropLotId": 3,
  "reservePrice": 120
}
```

## Try it with curl

```
curl -X POST http://localhost:8080/rest/api/listings -H "Content-Type: application/json" -d "{\"name\":\"maize\",\"cropLotId\":3,\"reservePrice\":120}"

curl http://localhost:8080/rest/api/listings

curl http://localhost:8080/rest/api/listings/3
```

(Postman works too. Only POST needs a body.)


## Known limitations

- Data is kept in memory and is lost on restart.
- `GET /listings/{id}` for an id that doesn't exist, and `GET /listings` when nothing is stored, throw `ResourceNotFoundException`. There is no exception handler yet, so these currently return `500` instead of `404`.
- POST returns `200`. A more standard answer is `201 Created` with a `Location` header.
- Posting the same `cropLotId` twice adds two entries.

## POSTMAN SCREENSHOTS
<img width="934" height="454" alt="image" src="https://github.com/user-attachments/assets/e2f6bcba-bb74-42c1-8445-5c1cfade253b" />

<img width="1025" height="451" alt="image" src="https://github.com/user-attachments/assets/b64f610e-f20b-4026-b067-596b0929bc46" />

<img width="945" height="702" alt="image" src="https://github.com/user-attachments/assets/f6ff12e4-b89e-45cf-95b9-8a1c73e24a37" />



