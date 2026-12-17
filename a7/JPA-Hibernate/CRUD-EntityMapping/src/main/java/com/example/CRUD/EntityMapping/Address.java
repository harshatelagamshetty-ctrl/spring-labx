package com.example.CRUD.EntityMapping;

import jakarta.persistence.Embeddable;

@Embeddable // this comes as an embedded entity in student entity in the database
public class Address {
    String houseNo;
    String street;
    String city;
    String state;
    String zip;
}