package org.cognizant.SunriseHospital.service;

import org.cognizant.SunriseHospital.entities.Doctor;
import org.cognizant.SunriseHospital.entities.Patient;
import org.springframework.stereotype.Service;

import java.util.List;


public interface DoctorService
{
    void create(Doctor doctor);

    List<Doctor> getAllDoctors();

    Doctor getById(Long id);

    List<Doctor> getBySpecalization(String specialization);

}
