package com.example.JPA_Relationship_Fetching_Demo.controller;

import com.example.JPA_Relationship_Fetching_Demo.entity.Student;
import com.example.JPA_Relationship_Fetching_Demo.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@AllArgsConstructor
@Data
public class StudentController {
    @Autowired
    private final StudentService studentService;

    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // n+1 problem
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // solving the n+1 problem using entity graph
    @GetMapping("/optimised")
    public List<Student> getAllStudentsOptimized() {
        return studentService.getAllStudentsWithDepartment();
    }

}
