package org.cognizant.SunriseHospital.service;

import org.cognizant.SunriseHospital.entities.Doctor;
import org.cognizant.SunriseHospital.repositories.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DoctorServiceImpl implements DoctorService
{
    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public void create(Doctor doctor)
    {
        doctorRepository.save(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors()
    {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor getById(Long id)
    {
        return doctorRepository.findById(id).orElse(null);
    }

    @Override
    public List<Doctor> getBySpecalization(String specialization)
    {
        return doctorRepository.findBySpecialization(specialization);
    }


}

