package com.example.custom_annotation_demo.validation;

import java.lang.annotation.*;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = myCustomAnnotation1.class)
@Documented
public @interface Employee {
    public String message() default "The Field must be of type Employee!!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
