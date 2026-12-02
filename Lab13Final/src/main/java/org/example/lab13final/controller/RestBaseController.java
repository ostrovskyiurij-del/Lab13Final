package org.example.lab13final.controller;

import lombok.RequiredArgsConstructor;
import org.example.lab13final.dto.PatientRequestDTO;
import org.example.lab13final.dto.PatientResponseDTO;
import org.example.lab13final.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class RestBaseController {

    private final PatientService patientService;

    @GetMapping
    public List<PatientResponseDTO> getAll() {
        return patientService.getAll();
    }

    @PostMapping
    public PatientResponseDTO createPatient(@RequestBody PatientRequestDTO dto) {
        return patientService.createPatient(dto);
    }

}
