package org.cognizant.SunriseHospital.service;

import org.cognizant.SunriseHospital.entities.Appointment;
import org.springframework.stereotype.Service;

import java.util.List;

public interface AppointmentService
{
    String create(Appointment appointment);

    List<Appointment> getAll(Appointment appointment);

    List<Appointment> getByDoctorId(Long id);

    List<Appointment> getByPatientId(Long id);
}
