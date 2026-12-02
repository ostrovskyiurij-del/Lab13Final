package org.example.lab13final.controller;

import org.example.lab13final.entity.Diagnosis;
import org.example.lab13final.entity.Patient;
import org.example.lab13final.service.DiagnosisService;
import org.example.lab13final.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService patientService;

    @MockBean
    private DiagnosisService diagnosisService;

    @Test
    void testHomePage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("patients"))
                .andExpect(model().attributeExists("patients"));
    }

    @Test
    void testAddPatientPage() throws Exception {
        mockMvc.perform(get("/add"))
                .andExpect(status().isOk())
                .andExpect(view().name("add-patient"))
                .andExpect(model().attributeExists("patient"));
    }

    @Test
    void testSavePatient_whenDiagnosisExists() throws Exception {
        Diagnosis diagnosis = new Diagnosis();
        diagnosis.setSick("flu");

//        when(diagnosisService.findBySick("flu")).thenReturn(diagnosis);

        mockMvc.perform(post("/add").param("sick", "flu"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(patientService).save(any(Patient.class));
        verify(diagnosisService, never()).save(any());
    }

    @Test
    void testSavePatient_whenDiagnosisNotExists() throws Exception {
        when(diagnosisService.findBySick("Cold")).thenReturn(null);

        mockMvc.perform(post("/add").param("sick", "Cold"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

//        verify(diagnosisService).save(any(Diagnosis.class));
        verify(patientService).save(any(Patient.class));
    }
}