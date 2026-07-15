package org.cognizant.SunriseHospital.entities;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Doctor
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(nullable = false,length = 100)
    private String name;

    @Column(nullable = false,length = 100)
    private String specialization;

    @Column(nullable = false)
    private int experience_years;

    private Double consultation_fee = 0.00;

}
