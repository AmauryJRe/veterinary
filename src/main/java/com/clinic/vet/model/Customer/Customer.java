package com.clinic.vet.model.Customer;

import com.clinic.vet.model.History.Animal;
import com.clinic.vet.model.History.CustomerHistory;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Customer extends CustomerHistory {


    private String customerType = CustomerType.PetOwner.name();


    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Animal> animals = new ArrayList<>();

    /**
     * Default type Pet Owner
     */
    public Customer() {
    }


    /**
     * Options:
     *
     * @param option to choose between species <br>
     *               1: PetOwner <br>
     *               2: Institution
     *
     */
    public Customer(int option) {
        switch (option) {
            case 1:
                customerType = CustomerType.PetOwner.name();
                break;
            case 2:
                customerType = CustomerType.Institution.name();
                break;
        }

    }

    public void addAnimal(Animal animal) {
        this.animals.add(animal);
        animal.setCustomer(this);
    }
}
