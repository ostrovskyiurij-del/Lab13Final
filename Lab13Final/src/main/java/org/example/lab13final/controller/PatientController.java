package org.example.lab13final.controller;

import lombok.RequiredArgsConstructor;
import org.example.lab13final.dto.UserRegistrationDTO;
import org.example.lab13final.entity.Diagnosis;
import org.example.lab13final.entity.Patient;
import org.example.lab13final.service.DiagnosisService;
import org.example.lab13final.service.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final DiagnosisService diagnosisService;

    @GetMapping()
    public String home(Model model) {
        model.addAttribute("title", "Головна сторінка");
        model.addAttribute("patients", patientService.getAll());
        return "patients";
    }

    @GetMapping("/add")
    public String addPatient(Model model) {
        model.addAttribute("patient", new Patient());
        return "add-patient";
    }

    @PostMapping("/add")
    public String savePatient(Patient patient, @RequestParam String sick) {
        Diagnosis diagnosis = diagnosisService.findEntityBySick(sick);
        if (diagnosis == null) {
            diagnosis = new Diagnosis();
            diagnosis.setSick(sick);
            diagnosisService.saveEntity(diagnosis);
        }
        patient.setDiagnosis(diagnosis);
        patientService.savePatients(patient);
        return "redirect:/";
    }

    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id){
        patientService.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editPatient(Model model, @PathVariable Long id) {
        Optional<Patient> patientOptional = patientService.findById(id);
        Patient patient = patientOptional.orElseThrow(() -> new RuntimeException("Пацієнта не знайдено"));
        model.addAttribute("patient", patient);
        return "edit-patient";
    }

    @PutMapping("/edit/{id}")
    public String updatePatient(Patient patient, @RequestParam String sick, @RequestParam String description,
                                @PathVariable Long id) {
        Diagnosis diagnosis = diagnosisService.findEntityBySick(sick);
        if (diagnosis == null) {
            diagnosis = new Diagnosis();
            diagnosis.setSick(sick);
        }
        diagnosis.setDescription(description);
        diagnosisService.saveEntity(diagnosis);

        patient.setDiagnosis(diagnosis);
        patient.setId(id);
        patientService.savePatients(patient);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam String type, @RequestParam String value, Model model) {
        List<Patient> patients;
        switch (type) {
            case "id":
                try{
                    Optional<Patient> patient = patientService.findById(Long.parseLong(value));
                    if (patient.isPresent()) {
                        patients = List.of(patient.get());
                        model.addAttribute("title", patient.get().getName());
                    } else {
                        patients = List.of();
                        model.addAttribute("title", "Головна сторінка");
                    }
                }catch(NumberFormatException e){
                    patients = List.of();
                    model.addAttribute("title", "ID має бути числом! Ви ввели: " + value);
                    model.addAttribute("error", "Такий id відсутній");
                }
                break;

            case "diagnosis":
                patients = patientService.findByDiagnosis(value);
                model.addAttribute("title", "Пошук по діагнозу");
                if(patients.isEmpty()){
                    model.addAttribute("title", "Головна сторінка");
                    model.addAttribute("error", "Такий діагноз відсутній");
                }
                break;

            default:
                patients = List.of();
                model.addAttribute("title", "Головна сторінка");
        }
        model.addAttribute("patients", patients);
        return "patients";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationDTO());
        return "register";
    }

}