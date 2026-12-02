package org.example.lab13final.repository;

import org.example.lab13final.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByDiagnosis_SickOrderByMedicalCardAsc(String sick);
}
