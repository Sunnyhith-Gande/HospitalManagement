package org.cognizant.SunriseHospital.service;

import org.cognizant.SunriseHospital.entities.Patient;
import java.util.List;
public interface PatientService 
{
    void createPatient(Patient patient);

    List<Patient> getAllPatients();

    Patient getById(Long id);
}
