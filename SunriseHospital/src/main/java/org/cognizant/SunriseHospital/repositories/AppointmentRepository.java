package org.cognizant.SunriseHospital.repositories;

import org.cognizant.SunriseHospital.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment,Long>
{
    Appointment findByDoctor_DoctorIdAndAppointmentDate(Long id, LocalDate date);

    List<Appointment> findByDoctor_DoctorId(Long id);

    List<Appointment> findByPatient_PatientId(Long id);
}
