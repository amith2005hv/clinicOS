package com.clinic.management.controller;

import com.clinic.management.entity.Patient;
import com.clinic.management.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;


    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }


    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
}