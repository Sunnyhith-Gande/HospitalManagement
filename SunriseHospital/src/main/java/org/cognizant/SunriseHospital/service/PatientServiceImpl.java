package org.cognizant.SunriseHospital.service;

import org.cognizant.SunriseHospital.entities.Patient;
import org.cognizant.SunriseHospital.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PatientServiceImpl implements PatientService
{
    @Autowired
    private PatientRepository patientRepository;

    @Override
    public void createPatient(Patient patient)
    {
        patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients()
    {
        return patientRepository.findAll();
    }

    @Override
    public Patient getById(Long id)
    {
        return patientRepository.findById(id).orElse(null);
    }
}
