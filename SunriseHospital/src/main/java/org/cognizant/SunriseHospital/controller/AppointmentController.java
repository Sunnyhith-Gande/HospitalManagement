package org.cognizant.SunriseHospital.controller;

import org.cognizant.SunriseHospital.entities.Appointment;
import org.cognizant.SunriseHospital.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController
{
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/create")
    public String createApp(@RequestBody Appointment appointment)
    {
        return appointmentService.create(appointment);
    }

    @GetMapping("/getall")
    public List<Appointment> getAll(Appointment appointment)
    {
        return appointmentService.getAll(appointment);
    }

    @GetMapping("/docId/{id}")
    public List<Appointment> getByDoctorId(@PathVariable Long id)
    {
        return appointmentService.getByDoctorId(id);
    }

    @GetMapping("patId/{id}")
    public List<Appointment> getByPatientId(@PathVariable Long id)
    {
        return appointmentService.getByPatientId(id);
    }
}
