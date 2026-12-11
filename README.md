<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:14532d,100:1e3a8a&height=240&section=header&text=AgriBid%20Labs&fontSize=64&fontColor=ffffff&desc=55%20labs%20%7C%20Spring%20Boot%204.1%20%2B%20Spring%20AI%202.0&descSize=22&descAlignY=68&animation=fadeIn" alt="AgriBid Labs" width="100%"/>

<br/>

[![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring AI](https://img.shields.io/badge/Spring%20AI-2.0.0-6DB33F?logo=spring&logoColor=white)](https://spring.io/projects/spring-ai)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Qdrant](https://img.shields.io/badge/Qdrant-vector%20DB-DC244C)](https://qdrant.tech/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)](https://docs.docker.com/compose/)
[![Labs](https://img.shields.io/badge/labs-55-success)](#-the-55-labs)
[![License](https://img.shields.io/badge/license-MIT-blue)](LICENSE)

**A hands-on engineering portfolio: 55 labs that rebuild the internals of a production-style
agricultural reverse-auction platform, from `@Version` locking and JWT to RAG, secure tool calling and MCP.**

[The project](#-the-project-agribid-nexus) ·
[Highlights](#-engineering-highlights) ·
[Architecture](#-architecture) ·
[Quick start](#-quick-start) ·
[All labs](#-the-55-labs) ·
[Honesty policy](#-honesty-policy)

</div>

---

## 🌾 The project: AgriBid Nexus

Farmers in many Indian markets sell a harvest without knowing a fair price.
**AgriBid Nexus** is a *reverse-auction engine*: a farmer lists a crop lot, **KYC-verified distributors bid openly**,
the winning bid becomes a **locked forward contract**, and delivery is tracked in **tranches**.
Gemini is used at three precise points: it **grades crop photos**, **suggests a reserve price from retrieved market
documents (RAG)**, and acts as a **negotiation co-pilot that calls real backend tools**.

This repository is the **lab bench** for that system. Each lab isolates one idea the real code depends on,
rebuilds it from scratch, proves it with a test or a run, and ends in its own commit.

> The full application lives in
> [`agribid-nexus`](https://github.com/harshatelagamshetty-ctrl/agribid-nexus).
> This repo is where I took it apart to understand every moving piece.

| The system in numbers | |
|---|---|
| Source | 111 Java files, about 4,200 lines |
| API | 21 REST mappings across 8 controllers |
| Persistence | 14 JPA entities (JOINED inheritance), 5 Flyway migrations |
| Roles | `FARMER` · `DISTRIBUTOR` · `AGRONOMIST` · `ADMIN` |
| AI | 3 `ChatClient` beans · 4 internal `@Tool` beans · MCP server (2 tools + 1 resource) · RAG on Qdrant · JDBC chat memory |
| Concurrency proof | 20-thread JUnit 5 test on a real PostgreSQL Testcontainer |

---

## ✨ Engineering highlights

These are the problems the labs are built around. Each one links to the labs that reproduce it.

| | Problem | What I built and proved | Labs |
|---|---|---|---|
| 🔒 | **Two distributors bid in the same second** | Optimistic locking with `@Version`. The losing `UPDATE ... WHERE version=?` touches zero rows, the API returns `409`, and a plain-Java lost-update demo shows the bug first. | A10.1, A10.2 |
| 🔑 | **JWT without trusting a library blindly** | HS256 sign and verify written from scratch, then a jjwt token service, filter, ownership rule and KYC gate. Clear 401 vs 403 semantics. | A11.1, A11.2 |
| ⏱️ | **Two app instances, one auction** | Reproduced duplicate winner e-mails, then fixed with a claim update and per-listing transactions. | A12.1, A12.2 |
| 🧮 | **Money and quantities** | `BigDecimal` everywhere, tranche splitting that never loses a gram. | A1.2, A13.2 |
| 📄 | **A consistent error contract** | RFC 9457 `ProblemDetail` with field errors through one `GlobalExceptionHandler`. | A6.1, A6.2 |
| 🐌 | **N+1 queries** | Reproduced with Hibernate statistics, then fixed three ways. | A7.2 |
| 📑 | **Pagination that does not duplicate rows** | Offset vs keyset side by side, with the duplicate bug reproduced. | A8.2 |
| 🤖 | **Structured AI output you can trust** | `.entity()` mapping plus post-parse validation and retry-with-repair. | B4.1, B4.2 |
| 🔎 | **RAG from first principles** | Mini-RAG in plain Java (chunk, embed, search, threshold), then Qdrant with `QuestionAnswerAdvisor`. | B7.1, B7.2 |
| 🛡️ | **LLMs that call tools safely** | `@Tool` that reads the user from `ToolContext`, plus a gateway with allow-list, argument typing, ownership checks and call budget. | B8.1, B8.2 |
| 🔌 | **MCP both ways** | Warehouse tools exposed as an MCP server, inspected, then consumed by a `ChatClient`. | B9.1, B9.2 |
| 📊 | **Production AI** | Per-user token bucket, daily budget, injection regression suite, evaluation harness (accuracy, precision, recall, groundedness). | B3.2, B10.1, B10.2 |

---

## 🏗️ Architecture

<p align="center">
  <img src="assets/architecture.svg" alt="AgriBid request path and AI layer" width="100%"/>
</p>

**Design rule that keeps it testable:** the `ai/` package is isolated. Business services never import `ChatClient`.
Controllers are the seam: they ask a business service to check ownership, then call into `ai/`.
Business logic can be tested without a language model.

### Domain model

```mermaid
erDiagram
    USER ||--o| FARMER_PROFILE : "is"
    USER ||--o| DISTRIBUTOR_PROFILE : "is"
    USER ||--o| AGRONOMIST_PROFILE : "is"
    FARMER_PROFILE ||--o{ CROP_LOT : owns
    CROP_LOT ||--o{ BID_LISTING : "listed as"
    BID_LISTING ||--o{ BID : receives
    DISTRIBUTOR_PROFILE ||--o{ BID : places
    BID_LISTING ||--o| FORWARD_CONTRACT : "becomes"
    FORWARD_CONTRACT ||--|| ORDER : "has"
    ORDER ||--o{ ORDER_FULFILLMENT : "delivered in"
    CROP_LOT }o--o{ PEST_TAG : tagged
    CROP_LOT }o--|| CATEGORY : in
    CROP_LOT }o--o| QUALITY_GRADE : graded

    BID_LISTING {
        decimal reservePrice
        decimal currentHighestBid
        instant closeTime
        long version "optimistic lock"
    }
    BID {
        decimal amount
        instant bidTimestamp
    }
```

### Auction lifecycle (state machines)

```mermaid
stateDiagram-v2
    direction LR
    state "Crop lot" as L {
        [*] --> DRAFT
        DRAFT --> GRADED : AI vision grading
        GRADED --> LISTED : publish listing
        LISTED --> SOLD : contract created
        LISTED --> EXPIRED
    }
    state "Auction" as A {
        [*] --> OPEN
        OPEN --> CLOSED : scheduler
        CLOSED --> CONTRACTED : convertToContract
    }
    state "Delivery" as D {
        [*] --> PENDING
        PENDING --> DELIVERED : PATCH /deliver
    }
```

### One bid, end to end

```mermaid
sequenceDiagram
    autonumber
    actor D as Distributor
    participant F as Security chain
    participant C as BidController
    participant S as BidService
    participant DB as PostgreSQL
    D->>F: POST /api/v1/listings/{id}/bids (Bearer JWT)
    F->>F: parse JWT, load user, KYC check
    F->>C: authenticated request
    C->>S: placeBid(listingId, BidRequest)
    S->>DB: load listing, verify OPEN
    S->>DB: UPDATE listing ... WHERE id=? AND version=?
    alt another bid won the race
        DB-->>S: 0 rows updated
        S-->>D: 409 Conflict (ProblemDetail), refresh and retry
    else success
        DB-->>S: 1 row updated
        S-->>D: 201 Created + Location
    end
```

### The AI pipeline

```mermaid
flowchart LR
    subgraph Ingest["RAG ingestion (admin)"]
        A[Market documents] --> B[Chunk] --> C[Embed] --> Q[(Qdrant)]
    end
    subgraph Ask["Reserve price suggestion"]
        U[Crop lot] --> R[QuestionAnswerAdvisor]
        Q -. top-k + threshold .-> R
        R --> G1[Gemini] --> V{Valid JSON?}
        V -- yes --> O[ReservePriceSuggestion record]
        V -- no --> RP[Repair + retry] --> G1
    end
    subgraph Co["Negotiation co-pilot"]
        M[Chat + windowed JDBC memory] --> G2[Gemini]
        G2 <--> T["@Tool gateway<br/>allow-list · ownership · budget"]
        G2 <--> MCP[MCP server: warehouse tools]
    end
```

---

## 🧰 Tech stack

| Layer | Choice | Why |
|---|---|---|
| Language | Java 21 | Records, pattern matching, source-launcher (`java Main.java`) for fast plain labs |
| Framework | Spring Boot **4.1.0** | Modular starters (`spring-boot-starter-webmvc`, `-flyway`, `-security-test`, ...) |
| AI | Spring AI **2.0.0** | `ChatClient`, advisors, structured output, tool calling, MCP |
| LLM | Gemini 2.5 Flash | Text and vision |
| Data | PostgreSQL 16, Flyway, Spring Data JPA, Hibernate | Versioned schema, optimistic locking |
| Vector store | Qdrant | RAG retrieval |
| Security | Spring Security, jjwt **0.13.0** (`jjwt-gson` runtime for Jackson 3) | Stateless JWT with KYC gate |
| API docs | springdoc **3.0.3** | Swagger UI |
| Testing | JUnit 5, Mockito, MockMvc, Testcontainers | Unit, web-slice, real-database concurrency |
| Tooling | Maven, Docker Compose, Git | Reproducible builds |

> **Boot 4 field notes.** Starters and test modules were split in Boot 4, and Jackson 3 has no `jjwt-jackson`
> adapter yet, hence `jjwt-gson`. Chasing these package moves is part of what these labs document.

---

## 🚀 Quick start

**Prerequisites:** JDK 21, Maven 3.9+, Docker Desktop, Git. A Gemini API key is needed only for the AI labs
(B2.1, B5.1, B7.2); the free tier is enough.

```bash
# 1. Clone
git clone https://github.com/harshatelagamshetty-ctrl/agribid-labs.git
cd agribid-labs

# 2. Plain Java labs need nothing else: one file, one command
cd plain-java/a1-1
java Main.java            # last line must read: ALL CHECKS PASSED

# 3. Spring labs: start shared services (PostgreSQL 16 + Qdrant)
cd ../..
export DB_PASSWORD=change-me
docker compose up -d

# 4. Secrets come from the environment, never from git
export GEMINI_API_KEY=...
export AGRIBID_JWT_SECRET=...

# 5. Run any Spring lab
cd spring-labs/a4-1-listings-api
./mvnw test
./mvnw spring-boot:run     # Swagger UI: http://localhost:8080/swagger-ui.html
```

### Repository layout

```text
agribid-labs/
├── README.md
├── docker-compose.yml        # PostgreSQL 16 + Qdrant
├── assets/                   # banner and diagrams
├── docs/
│   ├── screenshots/          # one proof screenshot per finished lab
│   └── ERRORS.md             # the ProblemDetail error contract
├── plain-java/               # run with: java Main.java (JDK 21, no libraries)
│   ├── a1-1/Main.java
│   ├── a2-1/Main.java
│   └── ...
└── spring-labs/              # one parent POM, one module per lab
    ├── pom.xml
    ├── a3-1-autoconfig/
    ├── a4-1-listings-api/
    └── ...
```

---

## 🧪 The 55 labs

**Legend**

- ✅ **Verified.** The exact code was compiled and run (plain Java with JDK 21, SQL on SQLite) and the output matches the lab book.
- 🧩 **Spring lab.** Written against AgriBid's real `pom.xml` and Boot 4 / Spring AI 2 naming; build and run it locally with Maven and Docker.

Tick the last column as you finish each lab and commit it.

### Part A: Spring Boot backend (17 chapters, 35 labs)

| ID | Lab | Level | Status | Done |
|---|---|---|:---:|:---:|
| A1.1 | Mini Bean Validation with reflection | Easy | ✅ | ☐ |
| A1.2 | Records, streams and `BigDecimal`: the bid leaderboard | Easy | ✅ | ☐ |
| A2.1 | Mini IoC container (constructor injection, singletons, cycles) | Medium | ✅ | ☐ |
| A2.2 | Reproduce the self-invocation trap with a JDK proxy | Medium | ✅ | ☐ |
| A3.1 | Write your own auto-configuration (a tiny starter) | Medium | 🧩 | ☐ |
| A3.2 | Typed configuration and profiles | Easy | 🧩 | ☐ |
| A4.1 | Listings API: DTOs, mapper, `201` + `Location`, MockMvc test | Medium | 🧩 | ☐ |
| A4.2 | `Idempotency-Key` for safe retries on `POST /bids` | Hard | 🧩 | ☐ |
| A5.1 | Class-level `@MinBidIncrement` with a testable validator | Medium | 🧩 | ☐ |
| A5.2 | Validation groups and cross-field rules | Medium | 🧩 | ☐ |
| A6.1 | `GlobalExceptionHandler` with `ProblemDetail` and field errors | Medium | 🧩 | ☐ |
| A6.2 | Error-contract kata: fix eight broken responses | Easy | 🧩 | ☐ |
| A7.1 | Listings, bids and parties (JOINED inheritance, `@Version`) | Medium | 🧩 | ☐ |
| A7.2 | Reproduce N+1 with Hibernate statistics, fix it three ways | Medium | 🧩 | ☐ |
| A8.1 | Dynamic search with Specifications and capped paging | Medium | 🧩 | ☐ |
| A8.2 | Offset vs keyset pagination: see the duplicate bug | Medium | ✅ | ☐ |
| A9.1 | Flyway migrations, Compose file, the checksum lesson | Medium | 🧩 | ☐ |
| A9.2 | Eight SQL drills on the AgriBid schema | Medium | ✅ | ☐ |
| A10.1 | Lost update vs optimistic version check, in plain Java | Medium | ✅ | ☐ |
| A10.2 | Concurrency integration test with Testcontainers | Hard | 🧩 | ☐ |
| A11.1 | HS256 JWT sign and verify from scratch | Medium | ✅ | ☐ |
| A11.2 | jjwt token service, filter, ownership rule, KYC manager | Hard | 🧩 | ☐ |
| A12.1 | Auction-close scheduler: per-listing transactions, claim update | Medium | 🧩 | ☐ |
| A12.2 | Two instances, one auction: duplicate e-mails, then fixed | Medium | ✅ | ☐ |
| A13.1 | Auction lifecycle as a tested state machine | Easy | ✅ | ☐ |
| A13.2 | Split quantities into tranches without losing a gram | Easy | ✅ | ☐ |
| A14.1 | Mockito unit tests for `placeBid`, every branch | Medium | 🧩 | ☐ |
| A14.2 | Mutation testing by hand: can your tests catch a bug? | Medium | ✅ | ☐ |
| A15.1 | Multi-stage Dockerfile and a three-service Compose stack | Medium | 🧩 | ☐ |
| A15.2 | Custom health indicator and request correlation id in logs | Medium | 🧩 | ☐ |
| A16.1 | Pricing strategies, factory and decorator | Medium | ✅ | ☐ |
| A16.2 | Decouple with domain events (Observer) | Medium | ✅ | ☐ |
| A17.1 | TTL + LRU cache with statistics and testable time | Medium | ✅ | ☐ |
| A17.2 | Spring cache on the MSP lookup, with eviction and a proof | Medium | 🧩 | ☐ |
| A17.3 | One timing aspect and one after-commit event | Medium | 🧩 | ☐ |

### Part B: Spring AI (10 chapters, 20 labs)

| ID | Lab | Level | Status | Done |
|---|---|---|:---:|:---:|
| B1.1 | Token and cost estimator for the three AI features | Easy | ✅ | ☐ |
| B1.2 | A/B test two prompts on a golden set | Medium | ✅ | ☐ |
| B2.1 | First `ChatClient` endpoint with Gemini | Easy | 🧩 | ☐ |
| B2.2 | Three `ChatClient` beans, tested with a mocked `ChatModel` | Medium | 🧩 | ☐ |
| B3.1 | Externalised `.st` prompt, rendered and tested | Easy | 🧩 | ☐ |
| B3.2 | Prompt-injection regression suite | Medium | ✅ | ☐ |
| B4.1 | `ReservePriceSuggestion` record with `.entity()` and validation | Medium | 🧩 | ☐ |
| B4.2 | Robust JSON extraction and retry-with-repair | Medium | ✅ | ☐ |
| B5.1 | Crop-grading endpoint with vision and a guarded upload | Hard | 🧩 | ☐ |
| B5.2 | Image magic-byte sniffing and upload validation | Easy | ✅ | ☐ |
| B6.1 | Negotiation chat with windowed JDBC memory | Hard | 🧩 | ☐ |
| B6.2 | Sliding-window chat memory | Medium | ✅ | ☐ |
| B7.1 | Mini-RAG in plain Java: chunk, embed, search, threshold | Hard | ✅ | ☐ |
| B7.2 | Qdrant ingestion and `QuestionAnswerAdvisor` | Hard | 🧩 | ☐ |
| B8.1 | Secure `@Tool`: highest bid for *my* listing, user from `ToolContext` | Hard | 🧩 | ☐ |
| B8.2 | Tool gateway: allow-list, typing, ownership, call budget | Hard | ✅ | ☐ |
| B9.1 | Expose warehouse tools as an MCP server and inspect them | Medium | 🧩 | ☐ |
| B9.2 | MCP client: add a server's tools to your `ChatClient` | Hard | 🧩 | ☐ |
| B10.1 | Per-user token bucket and daily AI budget | Medium | ✅ | ☐ |
| B10.2 | Evaluation harness: accuracy, precision, recall, groundedness | Medium | ✅ | ☐ |

**Totals:** 55 labs · 25 verified by running · 30 Spring labs to build locally · about 52 hours of work.

<!--
SCREENSHOT GALLERY (uncomment after you add real images to docs/screenshots/)

## 📸 Proof of work

| Swagger UI | Concurrency test green | Docker Compose up |
|---|---|---|
| ![Swagger](docs/screenshots/swagger.png) | ![Concurrency](docs/screenshots/concurrency-test.png) | ![Compose](docs/screenshots/compose.png) |

| 409 ProblemDetail | RAG answer with sources | Tool call trace |
|---|---|---|
| ![409](docs/screenshots/problem-409.png) | ![RAG](docs/screenshots/rag.png) | ![Tools](docs/screenshots/tools.png) |
-->

---

## 🎬 A 3-minute tour

1. **Swagger UI** at `http://localhost:8080/swagger-ui.html`: register a farmer and a KYC-verified distributor.
2. **Create a crop lot**, upload a photo, call `POST /{id}/grade` (vision).
3. **Ask for a reserve price** (RAG over retrieved market documents), then publish the listing.
4. **Fire concurrent bids**; watch exactly one win each race and the others receive a clean `409`.
5. **Close the auction**, convert to a contract, create an order, and record delivery tranches.
6. **Negotiate with the co-pilot**; inspect which tools it called and why a cross-user request was refused.

---

## 🧠 How I worked

- **Read, try, then compare.** Attempt each task before opening the solution; if stuck after 20 minutes, read one file, close it, rewrite it from memory.
- **Break it on purpose.** Most labs end with a deliberate failure (change a constraint, remove a lock) to see the test catch it.
- **One lab, one commit.** `git commit -m "lab A10.1: lost update vs version check, all checks pass"`.
- **Say it aloud.** Every chapter has a 60-second answer card, a follow-up ladder, a trap quiz and a whiteboard drill.

---

## 🛡️ Honesty policy

Every lab states whether it was **compiled and run** or **not built**. Plain Java and SQL labs show their real
output. Spring labs follow the real AgriBid dependencies but depend on Maven, Docker and API keys, so their
status reflects *my* machine, not a claim from a book.

**Known limits of the underlying system, and what I would do next:**

- Only one automated test exists in the original application (the concurrency test); more unit and web-slice tests are the first improvement.
- Enforce the `DISTRIBUTOR` role directly in the bidding rule.
- Move the AI call out of the open transaction.
- Fix the class-level validation error mapping.
- Single instance today; clustered scheduling needs a lock or Quartz (see A12.2).
- Not deployed and not load-tested.

---

## 🗺️ Roadmap

- [ ] GitHub Actions: build, test, and run the plain-Java labs on every push
- [ ] Nightly evaluation run of the golden set with a trend chart
- [ ] Rate limits and budgets on all AI endpoints
- [ ] Deploy the capstone (AgriBid-Lite) with Docker
- [ ] 60-second screen recording linked at the top of this README

---

## 🔐 Security

Secrets are environment variables only (`GEMINI_API_KEY`, `AGRIBID_JWT_SECRET`, `DB_PASSWORD`); `.env` is in `.gitignore`.
If a key ever reaches git history, revoke it at the provider first, then clean the repository.

---

## 👤 Author

**Telagamshetty Harsha Vardhan** (update with your full name)
[GitHub](https://github.com/harshatelagamshetty-ctrl) · [AgriBid Nexus](https://github.com/harshatelagamshetty-ctrl/agribid-nexus) · [LinkedIn](https://www.linkedin.com/in/YOUR-HANDLE) · [Email](mailto:YOUR-EMAIL)

*Open to backend / Spring Boot / AI-engineering roles.*

⭐ If this repo helped you, a star is appreciated.

## 📄 License

MIT. See [LICENSE](LICENSE).
