package org.example.lab13final.service;

import lombok.RequiredArgsConstructor;
import org.example.lab13final.entity.Diagnosis;
import org.example.lab13final.mapper.DiagnosisMapper;
import org.example.lab13final.repository.DiagnosisRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DiagnosisService {

    private final DiagnosisRepository diagnosisRepository;
    private final DiagnosisMapper diagnosisMapper;

    public Diagnosis findEntityBySick(String sick) {
        return diagnosisRepository.findBySick(sick);
    }

    public void saveEntity(Diagnosis diagnosis) {
        diagnosisRepository.save(diagnosis);
    }
}
