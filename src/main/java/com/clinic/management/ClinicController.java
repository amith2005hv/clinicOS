package com.clinic.management;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClinicController {

    @GetMapping("/status")
    public String getSystemStatus() {
        return "Clinic Management System backend is active and ready for patients.";
    }
}
