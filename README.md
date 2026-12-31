<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:14532d,100:1e3a8a&height=220&section=header&text=spring-labx&fontSize=72&fontColor=ffffff&desc=Spring%20Boot%20%E2%80%A2%20Spring%20Security%20%E2%80%A2%20Spring%20AI&descSize=20&descAlignY=68&animation=fadeIn" width="100%" alt="spring-labx"/>

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-6DB33F?logo=springboot&logoColor=white)
![Spring AI](https://img.shields.io/badge/Spring%20AI-2.x-6DB33F?logo=spring&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-6DB33F?logo=springsecurity&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-JPA-4169E1?logo=postgresql&logoColor=white)

**Focused, hands-on labs on how a modern Java backend works, from dependency injection to Retrieval-Augmented Generation.**

[Highlights](#-start-here) · [Spring AI](#-spring-ai) · [Backend](#-backend-engineering) · [Run it](#-run-a-lab) · [About me](#-about-me)

</div>

---

## 👋 Why this repo exists

Using a framework is easy. Explaining what it does is harder. Each lab here isolates **one concept** and builds it in code, many with written notes or screenshots of real requests and logs.

## ⭐ Start here

Short on time? These four show the most.

| Lab | What it demonstrates |
|---|---|
| 🔎 [**RAG pipeline**](<Spring AI/RAG>) | Document ingestion, similarity search and grounded answers **with citations** |
| 🔐 [**JWT authentication**](<Spring Security/JWT Authentication>) | Stateless security: BCrypt, a custom filter, signed expiring tokens |
| 🛠️ [**Tool calling**](<Spring AI/Tool Calling>) | An LLM invoking Java methods through `@Tool` |
| 🔁 [**Idempotent bidding**](<Spring-Boot-Database/Idempotency Implementation>) | `Idempotency-Key` so a retried request does not create a second bid |

### How the RAG lab works

```mermaid
flowchart LR
    D[Text documents] --> E[Embedding model] --> V[(Vector store)]
    Q[Question] --> S[Top-k similarity search]
    V --> S
    S --> P[Context-only prompt] --> L[LLM] --> A[Answer + citations]
```

The prompt tells the model to answer only from retrieved context, and to say so when the answer is not there.

## 🤖 Spring AI

| Lab | Concepts |
|---|---|
| [First AI REST API](<Spring AI/First REST AI API>) | `ChatClient` behind a REST endpoint |
| [Prompting](<Spring AI/Prompting>) | System and user messages, external `.st` prompt templates |
| [Structured output](<Spring AI/StructuredOutput>) | Model responses mapped to Java objects |
| [Streaming](<Spring AI/Streaming>) | Token streaming with `Flux<String>` |
| [Built-in advisors](<Spring AI/Advisors/InBuilt-Advisors>) | Request logging, sensitive-word guard |
| [Custom advisors](<Spring AI/Advisors/CustomAdvisors>) | Persona injection and response disclaimers |
| [Chat memory](<Spring AI/ChatMemory>) | Windowed memory, in-memory and persisted in PostgreSQL |
| [Embeddings](<Spring AI/Embeddings>) | Vector generation and semantic search |
| [RAG](<Spring AI/RAG>) | Ingest, search, ask, cite |
| [Tool calling](<Spring AI/Tool Calling>) | Date, time and alarm tools |

## ⚙️ Backend engineering

| Area | Lab | Concepts |
|---|---|---|
| Foundations | [Spring Core](<Spring-Core/Spring Core>) | IoC, beans, lifecycle, tight vs loose coupling |
| Foundations | [Spring Boot Starter](<Spring-Boot-Starter>) | Starter dependencies and auto-configuration |
| Core Java | [Generics](<Core-Java/genericsForSpringBoot>) | Generic types, bounds and wildcards |
| Core Java | [Custom constraint](<Core-Java/customConstraintValidationAnnotation>) | Writing your own validation annotation |
| REST | [Listings API](<Spring-Boot-Database/Listings REST API>) | Controller and service layers, DTOs, validation |
| REST | [Exception handling](<Exception-Handling/ExceptionHandling>) | Custom exceptions with `@RestControllerAdvice` |
| Validation | [Minimum bid increment](<Custom-Validation>) | Class-level constraint that checks the database |
| Data | [JPA and Hibernate](<JPA-Hibernate>) | `EntityManager`, entity mapping, embeddables |
| Data | [Relationships and fetching](<JPA-Relationships-and-Fetching>) | Lazy loading, the **N+1 problem**, `@EntityGraph` |
| Data | [Pagination](<Pagination>) | `Pageable`, sorting, page metadata |
| Reliability | [Idempotency](<Spring-Boot-Database/Idempotency Implementation>) | Safe retries, unique key constraint |
| Security | [Login flow](<Spring Security/Login Flow>) | `UserDetailsService`, password hashing |
| Security | [JWT](<Spring Security/JWT Authentication>) | Token issue, verification, stateless sessions |

## 📸 Proof it runs

A RAG `ask` request from Postman:

<img src="https://github.com/user-attachments/assets/5bda89c4-6791-4e1e-9208-f2475ff24434" width="85%" alt="RAG answer in Postman"/>

## 🚀 Run a lab

You need JDK 17+. Database labs need PostgreSQL, and AI labs need a Gemini or Groq API key, depending on the lab.

```bash
git clone https://github.com/harshatelagamshetty-ctrl/spring-labx.git
cd "spring-labx/Spring AI/RAG/RAG/demo"

export GROQ_API_KEY=your_key
export DB_PASSWORD=your_db_password
./mvnw spring-boot:run
```

Each lab is an independent project. Check its `application.properties` for the database name and required variables.

## 🧭 What's next

- Meaningful unit and integration tests
- Consistent error responses across labs
- A single Docker Compose setup for the database
- Continuous integration with GitHub Actions

## 🙋 About me

**Telagamshetty Harsha Vardhan**, second-year Computer Science student at SRM Institute of Science and Technology (class of 2029), minoring in Cyber Security. I am working towards **Application Security Engineering**, with backend development as the foundation and AI security as the long-term specialisation.

**Open to backend and applied AI internships.**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-connect-0A66C2)](https://linkedin.com/in/harsha-telagamshetty-986206393)
[![LeetCode](https://img.shields.io/badge/LeetCode-Harsha__8125-FFA116?logo=leetcode&logoColor=white)](https://leetcode.com/u/Harsha_8125)
[![GFG](https://img.shields.io/badge/GeeksforGeeks-profile-2F8D46?logo=geeksforgeeks&logoColor=white)](https://geeksforgeeks.org/profile/harshatelakw5c)

**Related project:** [AgriBid Nexus](https://github.com/harshatelagamshetty-ctrl/agribid-nexus), a reverse-auction platform for agricultural procurement.
