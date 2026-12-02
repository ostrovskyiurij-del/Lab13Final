package org.example.lab13final.mapper;

import org.example.lab13final.dto.DiagnosisDTO;
import org.example.lab13final.dto.PatientResponseDTO;
import org.example.lab13final.entity.Diagnosis;
import org.example.lab13final.entity.Doctor;
import org.example.lab13final.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface DiagnosisMapper {

    DiagnosisDTO toDiagnosisDto(Diagnosis entity);

    Diagnosis toEntity(DiagnosisDTO dto);

    // 🔥 важливо: кастом для doctors
    @Mapping(target = "doctors", expression = "java(mapDoctors(patient))")
    PatientResponseDTO toPatientResponseDto(Patient patient);

    default Set<String> mapDoctors(Patient patient) {
        return patient.getDoctors()
                .stream()
                .map(Doctor::getName)
                .collect(Collectors.toSet());
    }
}