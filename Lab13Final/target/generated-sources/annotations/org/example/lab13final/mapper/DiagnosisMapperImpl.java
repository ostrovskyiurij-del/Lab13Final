package org.example.lab13final.mapper;

import javax.annotation.processing.Generated;
import org.example.lab13final.dto.DiagnosisDTO;
import org.example.lab13final.dto.PatientResponseDTO;
import org.example.lab13final.entity.Diagnosis;
import org.example.lab13final.entity.Patient;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-14T20:01:26+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class DiagnosisMapperImpl implements DiagnosisMapper {

    @Override
    public DiagnosisDTO toDiagnosisDto(Diagnosis entity) {
        if ( entity == null ) {
            return null;
        }

        DiagnosisDTO diagnosisDTO = new DiagnosisDTO();

        diagnosisDTO.setSick( entity.getSick() );
        diagnosisDTO.setDescription( entity.getDescription() );

        return diagnosisDTO;
    }

    @Override
    public Diagnosis toEntity(DiagnosisDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Diagnosis diagnosis = new Diagnosis();

        diagnosis.setSick( dto.getSick() );
        diagnosis.setDescription( dto.getDescription() );

        return diagnosis;
    }

    @Override
    public PatientResponseDTO toPatientResponseDto(Patient patient) {
        if ( patient == null ) {
            return null;
        }

        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();

        patientResponseDTO.setId( patient.getId() );
        patientResponseDTO.setName( patient.getName() );
        patientResponseDTO.setAddress( patient.getAddress() );
        patientResponseDTO.setPhoneNumber( patient.getPhoneNumber() );
        patientResponseDTO.setMedicalCard( patient.getMedicalCard() );
        patientResponseDTO.setDiagnosis( toDiagnosisDto( patient.getDiagnosis() ) );

        patientResponseDTO.setDoctors( mapDoctors(patient) );

        return patientResponseDTO;
    }
}
