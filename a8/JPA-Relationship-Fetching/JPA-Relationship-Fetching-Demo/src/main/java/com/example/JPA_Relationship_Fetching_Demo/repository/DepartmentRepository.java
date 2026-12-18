package com.example.JPA_Relationship_Fetching_Demo.repository;

import com.example.JPA_Relationship_Fetching_Demo.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
