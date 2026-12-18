# JPA Relationship Fetching Demo

A simple Spring Boot project demonstrating important JPA and Hibernate concepts using a **Student–Department** relationship.

## Concepts Covered

- JPA Entity Relationships
- Cascade Operations
- Lazy Fetching
- N+1 Query Problem
- EntityGraph

---

## 1. Entity Relationships

We have two entities:

**Student**
- Each student belongs to one department.
- Multiple students can belong to the same department.

**Department**
- One department can have multiple students.

### Student.java

```java
@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
@JoinColumn(name = "department_id")
private Department department;
```

### Department.java

```java
@OneToMany(mappedBy = "department")
private List<Student> students = new ArrayList<>();
```

**Important:**
- `@ManyToOne` defines the owning side.
- `@OneToMany` defines the inverse side.
- `mappedBy = "department"` indicates that the relationship is already managed by the Student entity.
- The foreign key `department_id` exists in the Student table.

---

## 2. Cascade Operations

Cascade allows persistence operations performed on one entity to propagate to its associated entities.

For example:

```java
@ManyToOne(cascade = CascadeType.PERSIST)
private Department department;
```

When saving a new Student, Hibernate automatically persists its new Department.

### Request Body

```json
{
    "firstName": "Harsha",
    "lastName": "Vardhan",
    "department": {
        "name": "CSE"
    }
}
```

### What happens?

1. Student object is created.
2. Department object is created.
3. `studentRepository.save(student)` is executed.
4. Due to `CascadeType.PERSIST`, the Department is also saved.
5. Student is saved with the department's foreign key.

### Important Cascade Types

| Cascade Type | Purpose |
|---|---|
| PERSIST | Saves associated entities |
| MERGE | Merges associated entities |
| REMOVE | Deletes associated entities |
| REFRESH | Refreshes associated entities |
| DETACH | Detaches associated entities |
| ALL | Applies all cascade operations |

**Note:** Cascade propagation works in the direction in which it is configured.

---

## 3. Lazy Fetching

FetchType determines when Hibernate loads associated entities.

JPA provides two fetching strategies:

### LAZY

LAZY means the associated entity is fetched only when its data is accessed.

```java
@ManyToOne(fetch = FetchType.LAZY)
private Department department;
```

Example:

```java
Student student = studentRepository.findById(1L).get();
```

Initially, Hibernate fetches only the Student.

When we access:

```java
System.out.println(student.getDepartment().getName());
```

Hibernate fetches the Department if it hasn't already been loaded.

**LAZY = Load associated data when required.**

### EAGER

EAGER means the associated entity is loaded eagerly when the parent entity is fetched.

```java
@ManyToOne(fetch = FetchType.EAGER)
private Department department;
```

When fetching the Student, Hibernate also loads the associated Department.

**EAGER = Load associated data eagerly with the parent.**

### Default Fetch Types

| Relationship | Default Fetch Type |
|---|---|
| @OneToOne | EAGER |
| @OneToMany | LAZY |
| @ManyToOne | EAGER |
| @ManyToMany | LAZY |

---

## 4. N+1 Query Problem

The N+1 problem occurs when Hibernate executes:

- One query to fetch the main entities.
- N additional queries to fetch their associated entities.

### Example

```java
List<Student> students = studentRepository.findAll();

for (Student student : students) {
    System.out.println(student.getDepartment().getName());
}
```

Suppose we have 100 students.

**What happens?**

1. Hibernate executes one query to fetch all students.
2. The loop accesses each student's Department.
3. Hibernate fetches the associated departments when needed.
4. Additional SQL queries may be executed.

Total: Potentially 1 + N queries.

The number of additional queries may be lower if multiple students share the same Department because Hibernate's first-level cache can reuse already-loaded entities.

### Why does it happen?

With LAZY fetching, Hibernate delays loading associated entities until they are accessed.

When we access those associations repeatedly inside a loop, additional database queries can occur.

THIS ARE THE SQL LOGS DUE TO N+1 PROBLEM
<img width="779" height="114" alt="image" src="https://github.com/user-attachments/assets/f15ad5a8-deb3-49c3-bb56-6d5664e07387" />


**N+1 = One initial query + multiple additional queries.**

---

## 5. Solving N+1 Using EntityGraph

`@EntityGraph` allows us to specify which associated entities should be fetched along with the main entity.

### StudentRepository.java

```java
@Repository
public interface StudentRepository
        extends JpaRepository<Student, Long> {

    @EntityGraph(attributePaths = {"department"})
    @Query("SELECT s FROM Student s")
    List<Student> findAllWithDepartment();
}
```

### Explanation

```java
@EntityGraph(attributePaths = {"department"})
```

This tells Spring Data JPA to fetch the Department association along with the Student.

Now:

```java
List<Student> students =
        studentRepository.findAllWithDepartment();
```

Hibernate fetches Students and their Departments together using an appropriate fetching strategy, typically a SQL JOIN for this example.

This avoids repeatedly fetching each Department individually.

ONLY ONE SQL LOG IN THE CONSOLE (SOLVING THE N+1 PROBLEM USING ENTITYGRAPH)
<img width="1198" height="39" alt="image" src="https://github.com/user-attachments/assets/5e0710f1-c93c-418c-abd3-b24b586560bd" />


### EntityGraph vs JOIN FETCH

| EntityGraph | JOIN FETCH |
|---|---|
| Uses an annotation | Uses JPQL |
| Specifies associations to fetch | Explicitly defines a fetch join |
| Can be applied to repository methods | Used inside custom JPQL queries |

---

## 6. SQL Logging

To observe the SQL queries generated by Hibernate, add the following properties to `application.properties`.

```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.org.hibernate.orm.jdbc.bind=TRACE
```

Compare the SQL queries generated by normal fetching and EntityGraph to understand how the number of database queries changes.

---

## 7. Key Takeaways

| Concept | Purpose |
|---|---|
| Cascade | Propagates persistence operations between related entities |
| LAZY | Loads associated entities when accessed |
| EAGER | Loads associated entities eagerly |
| N+1 | Causes additional database queries when fetching associations |
| EntityGraph | Specifies associations to fetch and helps avoid N+1 |

### Final Understanding

- Cascade controls how persistence operations propagate.
- FetchType controls when associated entities are loaded.
- N+1 is a database performance problem.
- EntityGraph helps optimize fetching by specifying the required associations.

---

**Technologies Used:** Java, Spring Boot, Spring Data JPA, Hibernate, MySQL, Maven.
