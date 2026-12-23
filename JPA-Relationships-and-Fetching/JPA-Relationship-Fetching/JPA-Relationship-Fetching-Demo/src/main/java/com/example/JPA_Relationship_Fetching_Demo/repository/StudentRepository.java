package com.example.JPA_Relationship_Fetching_Demo.repository;

import com.example.JPA_Relationship_Fetching_Demo.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // normal fetching
    public List<Student> findAll();

    // fetching using entity graph
    @EntityGraph(attributePaths = {"department"})
    @Query("SELECT s FROM Student s")
    public List<Student> findAllWithDepartment();
}
