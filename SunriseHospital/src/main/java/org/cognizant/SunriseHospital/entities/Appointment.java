package org.cognizant.SunriseHospital.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.cognizant.SunriseHospital.Enum.StatusEnum;

import java.time.LocalDate;

@Entity
@Data
public class Appointment
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointment_id;

    @Column(nullable = false,name = "appointment_date")
    private LocalDate appointmentDate;

    @Enumerated(EnumType.STRING)
    private StatusEnum status = StatusEnum.scheduled;

    @Column(nullable = false,length = 255)
    private String reason;

    @ManyToOne
    @JoinColumn(name = "doctor_id",nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id",nullable = false)
    private Patient patient;

}
