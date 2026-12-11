package com.example.custom_annotation_demo.controller;

import com.example.custom_annotation_demo.payload.CustomDTO;
import com.example.custom_annotation_demo.validation.Employee;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CustomController {
    @PostMapping("/custom")
    public String register(@Valid @RequestBody CustomDTO customDTO) {
        return "Employee registered successfully";
    }
}
