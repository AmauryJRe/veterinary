package com.clinic.vet.model.History;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
@Entity
public class Visit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reason = "";
    private String Status = IllnessStatus.HEALTHY.name();
    private boolean needtreatment = false;
    private String treatment = "";
    private Date visitDate = null;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id")
//    @JsonIgnore
    private Animal animal;

    public Visit() {
    }

    @Override
    public String toString() {
        return "Visit{" +
                "reason='" + reason + '\'' +
                ", Status='" + Status + '\'' +
                ", needtreatment=" + needtreatment +
                ", treatment='" + treatment + '\'' +
                '}';
    }
}
