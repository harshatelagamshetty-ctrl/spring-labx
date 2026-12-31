<div align="center">

<code>@SpringBootApplication</code>

# Spring-labx

**From dependency injection to Retrieval-Augmented Generation**

</div>

```mermaid
flowchart LR
    n0(["Spring Core"]) --> n1(["REST + JPA"]) --> n2(["Security + JWT"]) --> n3(["Spring AI"]) --> n4(["RAG + Tools"])
    style n0 fill:#0b1220,stroke:#4ade80,stroke-width:2px,color:#4ade80
    style n1 fill:#0b1220,stroke:#34d399,stroke-width:2px,color:#34d399
    style n2 fill:#0b1220,stroke:#22d3ee,stroke-width:2px,color:#22d3ee
    style n3 fill:#0b1220,stroke:#60a5fa,stroke-width:2px,color:#60a5fa
    style n4 fill:#0b1220,stroke:#a78bfa,stroke-width:2px,color:#a78bfa
```

<div align="center">

<br/>

![Java 17](https://img.shields.io/badge/Java%2017-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot 4](https://img.shields.io/badge/Spring%20Boot%204-6DB33F?style=for-the-badge&logo=springboot&logoColor=white) ![Spring AI 2](https://img.shields.io/badge/Spring%20AI%202-111827?style=for-the-badge&logo=spring&logoColor=white) ![Spring Security](https://img.shields.io/badge/Spring%20Security-0f766e?style=for-the-badge&logo=springsecurity&logoColor=white) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)

### Every concept isolated. Built in code. Taken apart to see how it works.

[**✨ Highlights**](#-highlights) &nbsp;•&nbsp; [**🗺️ Path**](#️-the-path) &nbsp;•&nbsp; [**🔬 Under the hood**](#-under-the-hood) &nbsp;•&nbsp; [**📚 All labs**](#-spring-ai) &nbsp;•&nbsp; [**👋 About me**](#-about-me)

</div>

---

## ✨ Highlights

<sub>Click a title to open the lab.</sub>

<table>
<tr>
<td width="50%" valign="top">
<sub><b>🟣 SPRING AI</b></sub>
<h3><a href="Spring%20AI/RAG">RAG with citations</a></h3>
<p>Ingest documents, search by meaning,<br/>answer only from retrieved context.</p>
<code>GET /api/rag/ask</code>
</td>
<td width="50%" valign="top">
<sub><b>🔵 SECURITY</b></sub>
<h3><a href="Spring%20Security/JWT%20Authentication">Stateless JWT auth</a></h3>
<p>BCrypt hashing, a custom filter and<br/>signed tokens that expire in one hour.</p>
<code>Authorization: Bearer …</code>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<sub><b>🔷 AGENTIC AI</b></sub>
<h3><a href="Spring%20AI/Tool%20Calling">LLM tool calling</a></h3>
<p>The model picks a Java method<br/>and Spring AI runs it.</p>
<code>@Tool setAlarm(minutes)</code>
</td>
<td width="50%" valign="top">
<sub><b>🟢 RELIABILITY</b></sub>
<h3><a href="Spring-Boot-Database/Idempotency%20Implementation">Idempotent bidding</a></h3>
<p>A retried request returns the<br/>original bid, not a second one.</p>
<code>Idempotency-Key: …</code>
</td>
</tr>
</table>

---

## 🗺️ The path

```mermaid
flowchart LR
    n0(["<b>1. Java</b><br/>Generics, annotations"]) --> n1(["<b>2. Core</b><br/>IoC, DI, beans"]) --> n2(["<b>3. Web</b><br/>REST, validation"]) --> n3(["<b>4. Data</b><br/>JPA, paging"]) --> n4(["<b>5. Security</b><br/>Login, JWT"]) --> n5(["<b>6. AI</b><br/>RAG, tools"])
    style n0 fill:#0b1220,stroke:#4ade80,stroke-width:2px,color:#4ade80
    style n1 fill:#0b1220,stroke:#34d399,stroke-width:2px,color:#34d399
    style n2 fill:#0b1220,stroke:#2dd4bf,stroke-width:2px,color:#2dd4bf
    style n3 fill:#0b1220,stroke:#22d3ee,stroke-width:2px,color:#22d3ee
    style n4 fill:#0b1220,stroke:#60a5fa,stroke-width:2px,color:#60a5fa
    style n5 fill:#0b1220,stroke:#a78bfa,stroke-width:2px,color:#a78bfa
```

---

## 🔬 Under the hood

### 🔎 How a question becomes a cited answer

```mermaid
flowchart LR
    subgraph Ingest
      D[📄 Text files] --> E[🧬 Embeddings] --> V[(🗄️ Vector store)]
    end
    subgraph Ask
      Q[❓ Question] --> S[🎯 Top-k search] --> P[📝 Context-only prompt] --> L[🤖 LLM] --> A[✅ Answer + citations]
    end
    V --> S
```

### 🔐 How a JWT request is authenticated

```mermaid
sequenceDiagram
    autonumber
    actor U as Client
    participant A as API
    participant F as JwtFilter
    participant DB as PostgreSQL
    U->>A: POST /api/login
    A->>DB: load user, check BCrypt hash
    A-->>U: signed JWT (1 hour)
    U->>F: GET /api/hello + Bearer token
    F->>F: verify signature and expiry
    F->>DB: load user and role
    F-->>U: 200 OK
```

### 🧩 The one idea behind Spring

```java
// Tightly coupled: the class builds its own dependency
EmailNotification emailNotification = new EmailNotification();

// Loosely coupled: the dependency is handed in
public OrderService(EmailNotification emailNotification) {
    this.emailNotification = emailNotification;
}
```

---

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


---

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


---

## 📸 Real requests, real responses

<sub>Click to expand.</sub>

<details>
<summary><b>🔎 RAG: asking a question</b></summary>
<br/>
<img src="https://github.com/user-attachments/assets/5bda89c4-6791-4e1e-9208-f2475ff24434" width="90%" alt="🔎 RAG: asking a question"/>
</details>
<details>
<summary><b>⏰ Tool calling: setting an alarm</b></summary>
<br/>
<img src="https://github.com/user-attachments/assets/7013beb8-18d2-4977-8287-a6aadb6f68b0" width="90%" alt="⏰ Tool calling: setting an alarm"/>
</details>
<details>
<summary><b>📟 Tool calling: the server logs</b></summary>
<br/>
<img src="https://github.com/user-attachments/assets/2d8711b8-12b9-4caa-aefc-5138ea411e23" width="90%" alt="📟 Tool calling: the server logs"/>
</details>
<details>
<summary><b>🧠 Persistent conversation memory</b></summary>
<br/>
<img src="https://github.com/user-attachments/assets/dd887246-33d6-4382-bd57-a6168afad86c" width="90%" alt="🧠 Persistent conversation memory"/>
</details>
<details>
<summary><b>🧬 Semantic search</b></summary>
<br/>
<img src="https://github.com/user-attachments/assets/9931495b-b293-4ed0-b230-a3da880d1a41" width="90%" alt="🧬 Semantic search"/>
</details>


---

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


---

## 🙋 About me

**Telagamshetty Harsha Vardhan**, second-year Computer Science student at SRM Institute of Science and Technology (class of 2029), minoring in Cyber Security. I am working towards **Application Security Engineering**, with backend development as the foundation and AI security as the long-term specialisation.

**Open to backend and applied AI internships.**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-connect-0A66C2)](https://linkedin.com/in/harsha-telagamshetty-986206393)
[![LeetCode](https://img.shields.io/badge/LeetCode-Harsha__8125-FFA116?logo=leetcode&logoColor=white)](https://leetcode.com/u/Harsha_8125)
[![GFG](https://img.shields.io/badge/GeeksforGeeks-profile-2F8D46?logo=geeksforgeeks&logoColor=white)](https://geeksforgeeks.org/profile/harshatelakw5c)

**Related project:** [AgriBid Nexus](https://github.com/harshatelagamshetty-ctrl/agribid-nexus), a reverse-auction platform for agricultural procurement.

<div align="center">

---

**⭐ If a lab here helped you, a star is welcome.**

</div>
