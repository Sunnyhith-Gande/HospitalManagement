package org.cognizant.SunriseHospital.controller;

import org.cognizant.SunriseHospital.entities.Patient;
import org.cognizant.SunriseHospital.repositories.PatientRepository;
import org.cognizant.SunriseHospital.service.DoctorService;
import org.cognizant.SunriseHospital.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController
{
    @Autowired
    private PatientService patientService;

    @PostMapping("/create")
    public String create(@RequestBody Patient patient)
    {
        patientService.createPatient(patient);
        return "Patient record Created";
    }

    @GetMapping("/getall")
    public List<Patient> getAllPatients()
    {
        return patientService.getAllPatients();
    }

    @GetMapping("/id/{id}")
    public Patient getById(@PathVariable Long id)
    {
        return patientService.getById(id);
    }
}
