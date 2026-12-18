package com.example.JPA_Relationship_Fetching_Demo.service;

import com.example.JPA_Relationship_Fetching_Demo.entity.Student;
import com.example.JPA_Relationship_Fetching_Demo.repository.StudentRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Data
public class StudentService {

    @Autowired
    private final StudentRepository studentRepository;

    // Saving student and department using Cascade (automatically saves department along with student)
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        for (Student student : students) {
            System.out.println(student.getDepartment().getName());
        }
        return students;
    }

    public List<Student> getAllStudentsWithDepartment() {
        return studentRepository.findAllWithDepartment();
    }
}
