package com.clinic.vet.model.History;


import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.servlet.annotation.WebServlet;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@Getter
@Setter
@Entity
public class Wild extends Animal {

    private String name = "";

//    @OneToOne
//    @MapsId
//    @JoinColumn(name = "id")
//    private Animal animal;

    public Wild() {
    }

    @Override
    public String toString() {
        return "Wild Data: " + '\n' + "Name=" + name + '\n' + "Age=" + getAgeString() + '\n' + "LastVisit=" + getLastVisit() + '\n';
    }
}
