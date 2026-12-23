package com.example.CRUD.EntityMapping;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Data
public class StudentService {

    @Autowired
    private final StudentRepository studentRepository;

    @Transactional
    public Student getStudent(Long id) {
        return studentRepository.getById(id);
    }

    @Transactional
    public void save(Student student) {
        studentRepository.save(student);
    }

    @Transactional
    public void update(Student student, Long id) {
        studentRepository.update(student,id);
    }

    @Transactional
    public void delete(Long id) {
        studentRepository.delete(id);
    }
}
