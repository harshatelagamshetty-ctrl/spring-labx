package com.example.custom_annotation_demo.payload;

import com.example.custom_annotation_demo.validation.Employee;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public class CustomDTO {
    @NotNull
    public String firstName;
    @NotNull
    public String lastName;
    @Email
    public String email;
    @Employee
    public String type;
}
