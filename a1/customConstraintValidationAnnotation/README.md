# Custom Annotation Demo

A simple Spring Boot project demonstrating custom annotations using Jakarta Bean Validation.

## Concepts
- `@Target`
- `@Retention`
- `@Constraint`
- `ConstraintValidator`
- `@Valid`

## Implementation

**Custom Annotation:** `@Employee`

**Validator:** `MyCustomAnnotation1`

Accepts only:
- `Permanent`
- `Contract`

Other values fail validation.

## Dependency

`spring-boot-starter-validation`

These are the sample postman images for reference of the api work using the annotation
<img width="977" height="631" alt="image" src="https://github.com/user-attachments/assets/8e42ed8f-fc58-4d57-82e2-51c4109c9c82" />

<img width="942" height="747" alt="image" src="https://github.com/user-attachments/assets/88446eef-91c5-42ba-81e0-7906faf6716a" />

<img width="977" height="713" alt="image" src="https://github.com/user-attachments/assets/e8471d30-be20-4235-89f8-2d27538d381b" />



