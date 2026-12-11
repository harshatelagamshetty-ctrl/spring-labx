package com.example.custom_annotation_demo.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.List;

public class myCustomAnnotation1 implements ConstraintValidator<Employee, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        List<String> list= Arrays.asList("Permanent","Contract");
        return list.contains(value);
    }
}