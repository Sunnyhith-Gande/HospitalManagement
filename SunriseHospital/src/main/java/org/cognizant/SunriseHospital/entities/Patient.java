package org.cognizant.SunriseHospital.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.cognizant.SunriseHospital.Enum.GenderEnum;

@Entity
@Data
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_id")
    private Long patientId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private GenderEnum gender;

    @Column(nullable = false, length = 15)
    private String contactNumber;
}
