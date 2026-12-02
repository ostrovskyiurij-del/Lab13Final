package org.example.lab13final.service;

import lombok.RequiredArgsConstructor;
import org.example.lab13final.dto.PatientRequestDTO;
import org.example.lab13final.dto.PatientResponseDTO;
import org.example.lab13final.entity.Diagnosis;
import org.example.lab13final.entity.Doctor;
import org.example.lab13final.entity.Patient;
import org.example.lab13final.mapper.DiagnosisMapper;
import org.example.lab13final.repository.DiagnosisRepository;
import org.example.lab13final.repository.DoctorRepository;
import org.example.lab13final.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final DiagnosisRepository diagnosisRepository;
    private final DoctorRepository doctorRepository;
    private final DiagnosisMapper mapper;

    public void savePatients(Patient patient) {patientRepository.save(patient);}

    public List<PatientResponseDTO> getAll() {
        return patientRepository.findAll()
                .stream()
                .map(mapper::toPatientResponseDto)
                .toList();
    }



    public PatientResponseDTO createPatient(PatientRequestDTO dto) {
        Diagnosis diagnosis = diagnosisRepository.findBySick(dto.getDiagnosis().getSick());

        if(diagnosis == null) {
            diagnosis = new Diagnosis();
            diagnosis.setSick(dto.getDiagnosis().getSick());
        }

        diagnosis.setDescription(dto.getDiagnosis().getDescription());
        diagnosis = diagnosisRepository.save(diagnosis);

        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setAddress(dto.getAddress());
        patient.setPhoneNumber(dto.getPhoneNumber());
        patient.setMedicalCard(dto.getMedicalCard());
        patient.setDiagnosis(diagnosis);

        if(dto.getDoctorIds() != null) {
            Set<Doctor> doctors = new HashSet<>(doctorRepository.findAllById(dto.getDoctorIds()));
            patient.setDoctors(doctors);
        }

        Patient saved = patientRepository.save(patient);

        return mapper.toPatientResponseDto(saved);

    }

    public void deleteById(Long id){
        patientRepository.deleteById(id);
    }

    public Optional<Patient> findById(Long id){
        return patientRepository.findById(id);
    }

    public List<Patient> findByDiagnosis(String sick){
        return patientRepository.findByDiagnosis_SickOrderByMedicalCardAsc(sick);
    }
}
