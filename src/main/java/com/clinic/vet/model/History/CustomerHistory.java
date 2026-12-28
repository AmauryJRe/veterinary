package com.clinic.vet.model.History;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@MappedSuperclass
public class CustomerHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name = "";
    private String lastName = "";
    private int age = 0;
    private String address = "";



    @Override
    public String toString() {
        return "CustomerHistory: " +
                "Name:'" + name + ",\n" +
                "LastName:'" + lastName + ",\n" +
                ",Age:" + age + ",\n" +
                ",Address:'" + address;
    }
}
