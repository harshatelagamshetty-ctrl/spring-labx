# Spring Core – Basics

A simple introduction to the core Spring concepts: IoC, IoC Container, Dependency Injection, Beans, bean configuration, bean selection, and the bean lifecycle.

## 1. Inversion of Control (IoC)

**IoC is a design principle in which Spring takes responsibility for creating and managing application objects instead of the programmer creating and managing them manually.**

Without Spring, we might create an object ourselves:

```java
Engine engine = new Engine();
```

With Spring, we can ask Spring to manage the object as a bean.

**Remember:** IoC means the control of object creation and management is transferred to Spring.

## 2. IoC Container

The **IoC Container** is the part of Spring that creates, configures, wires, and manages beans.

Its main responsibilities include:

- Reading bean configuration.
- Creating bean objects.
- Injecting dependencies.
- Managing bean lifecycle.
- Providing beans when the application needs them.

The two main container interfaces are:

| Interface | Description |
|---|---|
| `BeanFactory` | Provides the basic IoC container functionality. |
| `ApplicationContext` | Provides the basic functionality plus additional application features. |

In typical Spring Boot applications, Spring uses an `ApplicationContext`.

## 3. Dependency Injection (DI)

**Dependency Injection is the technique of providing an object with the dependencies it needs, rather than making the object create those dependencies itself.**

Example:

```java
public class Engine {
}

public class Car {

    private final Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }
}
```

Here, `Car` depends on `Engine`. Spring can create the `Engine` bean and inject it through the `Car` constructor.

### Types of Dependency Injection

1. **Constructor Injection** – dependencies are provided through a constructor.
2. **Setter Injection** – dependencies are provided through setter methods.
3. **Field Injection** – dependencies are injected directly into fields.

**Recommended:** Prefer constructor injection in Spring applications. It makes required dependencies clear and supports immutable fields.

## 4. What is a Spring Bean?

A **Spring Bean** is an object that is created, configured, and managed by the Spring IoC Container.

For example, when Spring creates and manages an `Engine` object, that object is called an `Engine` bean.

## 5. Registering Beans: `@Configuration + `@Bean`

One common way to register a bean is to define it explicitly using a `@Bean` method inside a `@Configuration` class.

```java
public class Engine {

    public void start() {
        System.out.println("Engine started");
    }
}
```

```java
@Configuration
public class AppConfig {

    @Bean
    public Engine engine() {
        return new Engine();
    }
}
```

What happens?

1. `@Configuration` marks the class as a source of bean definitions.
2. Spring processes the `@Bean` method.
3. The method creates and returns an `Engine` object.
4. Spring registers the returned object as a bean in the IoC Container.

By default, the bean name is the method name: `engine`.

### Why use `@Bean`?

Use `@Bean` when you want to define the object's creation yourself, configure it, or register a class that you cannot annotate (for example, a class from a third-party library).

## 6. `@Component` vs `@Bean`

These are two common ways to register beans.

### `@Component` – automatic detection

```java
@Component
public class UserService {
}
```

Spring detects the class through component scanning and registers it as a bean.

### `@Bean` – explicit registration

```java
@Configuration
public class AppConfig {

    @Bean
    public UserService userService() {
        return new UserService();
    }
}
```

Here, you explicitly provide a method that creates and returns the object.

| `@Component` | `@Bean` |
|---|---|
| Applied to a class. | Applied to a method. |
| Spring detects the class through component scanning. | Spring processes the method and registers its returned object. |
| Useful for application classes that you develop. | Useful when you need explicit creation or configuration, including third-party classes. |

**Remember:**
- `@Component` – Let Spring discover this class.
- `@Bean` – Here is a method that creates the object Spring should manage.

Both approaches register beans in the same IoC Container.

## 7. `@Configuration`

`@Configuration` marks a class as a source of bean definitions, commonly through `@Bean` methods.

```java
@Configuration
public class AppConfig {

    @Bean
    public Engine engine() {
        return new Engine();
    }
}
```

`@Configuration` is not required for a class annotated with `@Component`.

A `@Bean` method can also be declared in another Spring-managed component, but that uses **lite configuration mode**. A full `@Configuration` class provides proxy-based handling of calls between its `@Bean` methods.

For example, in full configuration mode, a direct call from one `@Bean` method to another can return the existing singleton bean rather than creating a second instance.

## 8. `@Primary` and `@Qualifier`

These annotations help Spring choose the correct bean when multiple beans of the same type are available for injection.

First, define an interface and two implementations:

```java
public interface PaymentService {
    void pay();
}
```

```java
public class UpiPayment implements PaymentService {

    @Override
    public void pay() {
        System.out.println("UPI Payment");
    }
}
```

```java
public class CardPayment implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Card Payment");
    }
}
```

Register both using `@Configuration` and `@Bean`:

```java
@Configuration
public class PaymentConfig {

    @Bean
    @Primary
    public PaymentService upiPayment() {
        return new UpiPayment();
    }

    @Bean
    public PaymentService cardPayment() {
        return new CardPayment();
    }
}
```

### `@Primary`

`@Primary` marks the preferred bean when Spring has multiple candidates and no more specific selection is given.

```java
@Service
public class OrderService {

    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
```

Here, Spring injects `upiPayment` because it is marked `@Primary`.

### `@Qualifier`

`@Qualifier` explicitly selects a bean by its qualifier (commonly its bean name).

```java
@Service
public class OrderService {

    private final PaymentService paymentService;

    public OrderService(
            @Qualifier("cardPayment") PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
```

Here, Spring injects `cardPayment`, even though `upiPayment` is marked `@Primary`.

| `@Primary` | `@Qualifier` |
|---|---|
| Marks a preferred/default candidate. | Selects a specific candidate at the injection point. |
| Used on a bean definition. | Commonly used at the injection point. |

**Remember:**
- `@Primary` – Prefer this bean by default.
- `@Qualifier` – Inject this specifically named/qualified bean.

## 9. Bean Lifecycle

The **bean lifecycle** is the sequence of stages a bean goes through, from creation until destruction.

The diagram below shows the main stages.

<img width="1365" height="674" alt="image" src="https://github.com/user-attachments/assets/da18a600-28ec-4291-a1db-af677d127e48" />


### 1. Instantiation

Spring creates the bean object.

For example, Spring invokes the method below and obtains the returned object:

```java
@Bean
public Engine engine() {
    return new Engine();
}
```

### 2. Population of Properties

Spring supplies the bean's dependencies and populates its properties. This includes dependency injection.

For example, Spring injects an `Engine` bean into a `Car` bean.

### 3. Initialization

After the bean has been created and its dependencies have been supplied, Spring performs initialization callbacks.

Common initialization mechanisms include:

- `@PostConstruct`
- `InitializingBean.afterPropertiesSet()`
- A custom init method configured using `@Bean(initMethod = "...")`

When all are configured, their callback order is `@PostConstruct`, `afterPropertiesSet()`, then the custom init method. Bean post-processors also run before and after initialization callbacks.

Example:

```java
@PostConstruct
public void init() {
    System.out.println("Bean initialized");
}
```

### 4. Ready for Use

After initialization and post-processing, the bean is ready for the application to use.

### 5. Destruction

When the application context shuts down, Spring invokes destruction callbacks for beans whose destruction lifecycle it manages.

Common destruction mechanisms include:

- `@PreDestroy`
- `DisposableBean.destroy()`
- A custom destroy method configured using `@Bean(destroyMethod = "...")`

Example:

```java
@PreDestroy
public void cleanup() {
    System.out.println("Cleaning up before destruction");
}
```

**Note:** Spring manages destruction callbacks for singleton beans when the application context closes. For prototype-scoped beans, Spring creates and configures them but does not manage their complete destruction lifecycle.

## 10. Quick Revision

| Concept | Meaning |
|---|---|
| IoC | Spring takes control of object creation and management. |
| IoC Container | Creates, configures, wires, and manages beans. |
| DI | Provides an object's required dependencies. |
| Bean | An object managed by Spring. |
| `@Component` | Lets Spring discover a class through component scanning. |
| `@Bean` | Registers the object returned by a method. |
| `@Configuration` | Marks a class as a source of bean definitions. |
| `@Primary` | Marks the preferred bean candidate. |
| `@Qualifier` | Selects a specific bean candidate. |
| `@PostConstruct` | Runs an initialization callback. |
| `@PreDestroy` | Runs a destruction callback. |

### The big picture

```text
                    IoC
                     |
          Spring takes control
                     |
                     v
               IoC Container
                     |
              Creates/manages
                     |
                     v
                   Beans
                     |
              Need dependencies
                     |
                     v
                    DI
                     |
           Dependencies injected
                     |
                     v
              Application runs
```
<img width="452" height="434" alt="image" src="https://github.com/user-attachments/assets/d3fa5b53-dc52-4900-9654-4cb02df02832" />




========================================
   IMPORTANT SPRING BOOT ANNOTATIONS
========================================

1. @Component
----------------
Purpose:
Marks a class as a Spring-managed component.
Spring automatically detects it through component scanning
and registers it as a bean.

2. @Service
----------------
Purpose:
Used to identify the service or business logic layer.

3. @Repository
----------------
Purpose:
Used to identify the data access layer.
Also supports persistence exception translation.

4. @Configuration
----------------
Purpose:
Marks a class as a source of bean definitions.

5. @Bean
----------------
Purpose:
Explicitly registers the object returned by a method
as a Spring Bean.

6. @Autowired
----------------
Purpose:
Automatically injects dependencies into a class.

Note:
Optional when the class has only one constructor.

7. @Qualifier
----------------
Purpose:
Selects a specific bean when multiple beans
of the same type are available.

8. @Primary
----------------
Purpose:
Marks a bean as the preferred candidate when
multiple beans of the same type are available.

9. @Scope
----------------
Purpose:
Defines the scope of a Spring Bean.

Important scopes:
- Singleton (Default)
- Prototype
- Request
- Session

10. @Lazy
----------------
Purpose:
Delays bean initialization until it is first requested.

11. @Value
----------------
Purpose:
Injects values from application.properties
or other supported property sources.

Example:

@Value("${app.name}")
private String appName;

12. @PostConstruct
----------------
Purpose:
Executes initialization logic after dependency injection.

13. @PreDestroy
----------------
Purpose:
Executes cleanup logic before a managed bean is destroyed.

14. @RestController
----------------
Purpose:
Used to create REST API controllers.

Combines:
- @Controller
- @ResponseBody

15. @Controller
----------------
Purpose:
Handles Spring MVC web requests and typically
returns view names.

16. @ComponentScan
----------------
Purpose:
Specifies packages that Spring should scan
to discover components.

Note:
@SpringBootApplication includes component scanning
by default from the main application package
and its subpackages.


========================================
       QUICK REVISION
========================================

@Component       -> General-purpose bean.

@Service          -> Business logic layer.

@Repository       -> Data access layer.

@Configuration   -> Configuration class.

@Bean             -> Explicit bean registration.

@Autowired        -> Dependency injection.

@Qualifier        -> Select a specific bean.

@Primary          -> Default preferred bean.

@Scope            -> Define bean scope.

@Lazy             -> Lazy initialization.

@Value            -> Inject property values.

@PostConstruct    -> Initialization callback.

@PreDestroy       -> Destruction callback.

@RestController   -> REST API controller.

@Controller       -> MVC controller.

@ComponentScan    -> Component scanning.


========================================
       STUDY PRIORITY
========================================

HIGH PRIORITY:
1. @Component
2. @Service
3. @Repository
4. @Configuration
5. @Bean
6. @Autowired
7. @Qualifier
8. @Primary
9. @Scope
10. @Value
11. @PostConstruct
12. @PreDestroy

UNDERSTAND:
13. @Lazy
14. @RestController
15. @Controller
16. @ComponentScan

========================================

**Key takeaway:** Understand how Spring creates beans, injects dependencies, chooses between multiple beans, and manages their lifecycle. These concepts form the foundation of Spring Core and are used throughout Spring Boot.
