package com.example.CRUD.EntityMapping;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@Data
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private final StudentService studentService;

    @Transactional
    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable Long id){
        return studentService.getStudent(id);
    }

    @Transactional
    @PostMapping("/student")
    public ResponseEntity<String> saveStudent(@RequestBody Student student){
        studentService.save(student);
        return ResponseEntity.ok().body("Student has been saved successfully");
    }

    @Transactional
    @PutMapping("/student/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable Long id, @RequestBody Student student){
        studentService.update(student,id);
        return ResponseEntity.ok("Student updated successfully");
    }

    @Transactional
    @DeleteMapping("/student/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.delete(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
}