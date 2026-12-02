package org.example.lab13final.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class PatientRequestDTO {

    private String name;
    private String address;
    private String phoneNumber;
    private int medicalCard;
    private DiagnosisDTO diagnosis;

    private Set<Long> doctorIds;

}