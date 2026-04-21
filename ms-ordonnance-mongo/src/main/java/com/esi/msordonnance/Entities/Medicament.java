package com.esi.msordonnance.Entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Transient;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Medicament {

    private Long idMed;

    private String nom;
    private int duree;
    private String dosage;
    private double cout;

    @Transient
    private Ordonnance ordonnance;

}
