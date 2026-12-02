package org.example.lab13final.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "diagnosis")
public class Diagnosis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sick;

    private String description;

    @Override
    public String toString(){
        return sick + description;
    }

    public Diagnosis() {}

    public Diagnosis(String sick, String description) {
        this.sick = sick;
        this.description = description;
    }
}