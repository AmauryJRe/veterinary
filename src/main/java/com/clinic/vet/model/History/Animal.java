package com.clinic.vet.model.History;


import com.clinic.vet.model.Customer.Customer;
import com.clinic.vet.model.Taxonomy.Taxonomy;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type",
        requireTypeIdForSubtypes = OptBoolean.FALSE)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Pet.class, name = "PET"),
        @JsonSubTypes.Type(value = Wild.class, name = "WILD")
})
public class Animal {
    @Id
    @Getter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    private short[] age = new short[4];
    @Setter
    @Getter
    private Date lastVisit = null;
    @Setter
    @Getter
    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Visit> visits = new ArrayList<>();

    @Setter
    @Getter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "taxonomy_id")
    private Taxonomy taxonomy;

    @Setter
    @Getter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    @JsonBackReference
    private Customer customer;

//    @Getter
//    @OneToOne(mappedBy = "animal",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
//    @JsonManagedReference("animal-pet")
//    private Pet pet;
//
//    @Getter
//    @OneToOne(mappedBy = "animal",cascade = CascadeType.ALL)
//    private Wild wild;

    public Animal() {
    }

    public String getAgeString() {
        return String.format("Years:%s! Months:%s! Weeks:%s! Days:%s!", age[0], age[1], age[2], age[3]);
    }

//    public void setPet(Pet pet) {
//        if (pet != null) {
//            pet.setAnimal(this);
//        }
//        this.pet = pet;
//    }
//
//    public void setWild(Wild wild) {
//        if (wild != null) {
//            wild.setAnimal(this);
//        }
//        this.wild = wild;
//    }

    public void addVisit(Visit visit) {
        this.visits.add(visit);
        visit.setAnimal(this);
    }

    public void updateVisit(int position, Visit visit) {
        visits.set(position, visit);
    }

}
