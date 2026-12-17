package com.example.CRUD.EntityMapping;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(
            name="first_Name",
            nullable = false,
            length=5
    )
    String firstName;
    @Transient // will not be present in the database table
    String lastName;
    @Embedded
    Address address;
}
