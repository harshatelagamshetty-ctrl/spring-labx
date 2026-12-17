package com.example.CRUD.EntityMapping;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
@Data
public class StudentRepository {

    @PersistenceContext // this is responsible creating the new entityManager and new persistenceContext at every Transaction
    private final EntityManager entityManager; //  a jpa implementation of handling the data

    public Student getById(Long id){
        return entityManager.find(Student.class, id);
    }

    public void save(Student student){
        entityManager.persist(student);
    }

    public void delete(Long id){
        Student student=entityManager.find(Student.class, id);
        entityManager.remove(student);
    }

    public void update(Student student,Long id){
        Student  student1=entityManager.find(Student.class, id);
        student1.setFirstName(student.getFirstName());
        student1.setLastName(student.getLastName());
    }

}