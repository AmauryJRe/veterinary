package com.clinic.vet.model.History;


import com.clinic.vet.model.Customer.Customer;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Pet extends Animal {

    private String name = "";

//    @OneToOne(fetch = FetchType.EAGER)
//    @MapsId
//    @JoinColumn(name = "id")
//    @JsonBackReference("animal-pet")
//    private Animal animal;

    public Pet() {
    }

    @Override
    public String toString() {
        return "Pet Data: " + '\n' + "Name=" + name + '\n' + "Age=" + getAgeString() + '\n' + "LastVisit=" + getLastVisit() + '\n';
    }
}
