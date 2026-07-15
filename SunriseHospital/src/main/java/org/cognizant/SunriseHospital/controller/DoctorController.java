package org.cognizant.SunriseHospital.controller;

import org.cognizant.SunriseHospital.entities.Doctor;
import org.cognizant.SunriseHospital.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController
{
    @Autowired
    private DoctorService doctorService;

    @PostMapping("/create")
    public String create(@RequestBody Doctor doctor)
    {
        doctorService.create(doctor);
        return "Added";
    }

    @GetMapping("/getall")
    public List<Doctor> getAll()
    {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/id/{id}")
    public Doctor get(@PathVariable Long id)
    {
        return doctorService.getById(id);
    }

    @GetMapping("/spec/{specialization}")
    public List<Doctor> getBySpecialization(@PathVariable String specialization)
    {
        return doctorService.getBySpecalization(specialization);
    }
}
