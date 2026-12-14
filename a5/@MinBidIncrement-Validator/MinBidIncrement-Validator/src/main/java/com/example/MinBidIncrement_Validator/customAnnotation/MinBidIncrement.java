package com.example.MinBidIncrement_Validator.customAnnotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.springframework.context.annotation.Configuration;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = customAnnotation.class)
public @interface MinBidIncrement {
    public String message() default "Please increase the bidding amount";
    public Class<?>[] groups() default {};
    public Class<? extends Payload>[] payload() default {};
}
