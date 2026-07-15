package org.cognizant.SunriseHospital.service;


import org.cognizant.SunriseHospital.Enum.StatusEnum;
import org.cognizant.SunriseHospital.entities.Appointment;
import org.cognizant.SunriseHospital.entities.Doctor;
import org.cognizant.SunriseHospital.repositories.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService
{
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public String create(Appointment appointment)
    {
        Doctor d = appointment.getDoctor();
        Long id = d.getDoctorId();
        Appointment a = appointmentRepository.findByDoctor_DoctorIdAndAppointmentDate(id, appointment.getAppointmentDate());
        if (a == null)
        {
            appointmentRepository.save(appointment);
            return "Appointment created";
        }
        else if (a.getStatus() == StatusEnum.completed)
        {
            appointmentRepository.save(appointment);
            return "Appointment created";
        }
        else
        {
            return "Doctor ABI THO BUSY HAI";
        }
    }

    @Override
    public List<Appointment> getAll(Appointment appointment)
    {
        return appointmentRepository.findAll();
    }

    @Override
    public List<Appointment> getByDoctorId(Long id)
    {
        return appointmentRepository.findByDoctor_DoctorId(id);
    }

    @Override
    public List<Appointment> getByPatientId(Long id)
    {
        return appointmentRepository.findByPatient_PatientId(id);
    }
}
