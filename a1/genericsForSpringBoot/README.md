# Java Generics – Spring Boot

A practical guide to Java Generics and their applications in Spring Boot development.

## 1. What are Generics?

Generics allow classes, interfaces and methods to work with different data types while maintaining compile-time type safety.

### Without Generics

```java
List list = new ArrayList();

list.add("Harsha");
list.add(100);

String name = (String) list.get(0);
```

### With Generics

```java
List<String> list = new ArrayList<>();

list.add("Harsha");

// list.add(100); // Compilation error

String name = list.get(0);
```

**Advantages:**
- Type safety
- Code reusability
- No unnecessary typecasting
- Compile-time error detection

---

## 2. Generic Type Parameters

Commonly used generic symbols:

| Symbol | Meaning |
|---|---|
| T | Type |
| E | Element |
| K | Key |
| V | Value |
| R | Return Type |

These are naming conventions, not reserved keywords.

---

## 3. Generic Classes

A generic class can work with different data types.

```java
public class Box<T> {

    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}
```

### Usage

```java
Box<String> box = new Box<>();

box.setValue("Harsha");

String result = box.getValue();
```

Here, `T` is replaced with `String`.

---

## 4. Generic Interfaces

An interface can also use generics.

```java
public interface Repository<T, ID> {

    T save(T entity);

    T findById(ID id);

    void deleteById(ID id);
}
```

### Usage

```java
public class EmployeeRepository
        implements Repository<Employee, Long> {

    // Implement interface methods
}
```

Here:
- T = Employee
- ID = Long

---

## 5. Generic Methods

Generic methods allow methods to accept different data types.

```java
public <T> void printData(T data) {

    System.out.println(data);
}
```

### Usage

```java
printData("Harsha");

printData(100);

printData(10.5);
```

The method automatically determines the type.

---

## 6. Bounded Type Parameters

Bounded types restrict the types that can be passed.

### Upper Bound

Using `extends`:

```java
public <T extends Number> void printNumber(T number) {

    System.out.println(number);
}
```

Accepts:
- Integer
- Double
- Float
- Long

Does not accept String.

---

## 7. Wildcards

Wildcards represent unknown types.

### A. Unbounded Wildcard (?)

```java
public void print(List<?> list) {

    System.out.println(list);
}
```

Accepts any type of List.

### B. Upper Bounded Wildcard (? extends)

```java
public void print(List<? extends Number> list) {

    System.out.println(list);
}
```

Accepts Number and its subclasses.

Examples:
- List<Integer>
- List<Double>
- List<Float>

### C. Lower Bounded Wildcard (? super)

```java
public void print(List<? super Integer> list) {

    System.out.println(list);
}
```

Accepts:
- List<Integer>
- List<Number>
- List<Object>

---

## 8. PECS Principle

PECS stands for:

**Producer Extends, Consumer Super**

- Use `extends` when you primarily read values from a collection.
- Use `super` when you primarily insert values into a collection.

---

## 9. Type Erasure

Java implements generics using a mechanism called Type Erasure.

Generic type information is primarily removed during compilation.

Example:

```java
List<String> names = new ArrayList<>();
```

At runtime, the generic type parameter is erased, and the underlying collection operates as a List.

---

# 10. Generics in Spring Boot

Generics are extensively used in Spring Boot applications.

## A. JpaRepository<Entity, ID>

```java
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {
}
```

- Employee → Entity type.
- Long → Primary key type.

Spring Data JPA provides predefined CRUD operations.

## B. ResponseEntity<T>

Used to define the HTTP response body type.

```java
@GetMapping("/{id}")
public ResponseEntity<Employee> getEmployee() {

    Employee employee = new Employee();

    return ResponseEntity.ok(employee);
}
```

Other examples:

```java
ResponseEntity<String>

ResponseEntity<Integer>

ResponseEntity<List<Employee>>

ResponseEntity<EmployeeDTO>
```

## C. List<T>

Used to store collections of objects.

```java
public List<Employee> getAllEmployees() {

    return employeeRepository.findAll();
}
```

## D. Optional<T>

Used to represent a value that may or may not be present.

```java
public Optional<Employee> getEmployee(Long id) {

    return employeeRepository.findById(id);
}
```

## E. ConstraintValidator<A,T>

Used when implementing custom validation annotations.

```java
public class EmployeeValidator
        implements ConstraintValidator<Employee, String> {

    @Override
    public boolean isValid(
            String value,
            ConstraintValidatorContext context) {

        return value != null;
    }
}
```

- Employee → Annotation type.
- String → Type being validated.

## F. Page<T>

Used for pagination in Spring Data JPA.

```java
public Page<Employee> getEmployees(Pageable pageable) {

    return employeeRepository.findAll(pageable);
}
```

---

# 11. Custom Generic API Response

Generics are useful when building reusable API response structures.

### ApiResponse.java

```java
public class ApiResponse<T> {

    private boolean success;

    private String message;

    private T data;
}
```

### Usage

```java
ApiResponse<Employee>

ApiResponse<Product>

ApiResponse<List<Employee>>
```

One generic class can represent responses containing different data types.

---

# 12. Important Spring Boot Generic Classes

| Component | Example | Purpose |
|---|---|---|
| JpaRepository | `JpaRepository<Employee, Long>` | Database operations |
| ResponseEntity | `ResponseEntity<Employee>` | HTTP responses |
| List | `List<Employee>` | Collections |
| Optional | `Optional<Employee>` | Optional values |
| Page | `Page<Employee>` | Pagination |
| ConstraintValidator | `ConstraintValidator<Employee, String>` | Custom validation |
| ApiResponse | `ApiResponse<Employee>` | Reusable API responses |

---

## Key Takeaways

1. Generics provide compile-time type safety.
2. Generic classes and interfaces improve code reusability.
3. Wildcards allow flexible generic type handling.
4. PECS helps determine when to use `extends` and `super`.
5. Spring Boot extensively uses generics in repositories, controllers and validation.

**Core Concept:** Generics allow developers to build reusable, type-safe components that work with different data types without duplicating code.
