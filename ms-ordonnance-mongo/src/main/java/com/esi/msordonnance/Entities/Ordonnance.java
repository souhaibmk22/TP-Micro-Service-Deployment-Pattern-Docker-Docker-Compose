package com.esi.msordonnance.Entities;

import com.esi.msordonnance.DTO.PatientDTO;
import com.esi.msordonnance.DTO.RemboursementDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Document(collection = "ordonnances")
@Data @AllArgsConstructor
@NoArgsConstructor
public class Ordonnance {
    @Id
    private Long idOrdonnance;

    private LocalDate dateOrdonnance;

    private List<Medicament> medicaments;

    private Long idPatient;
    private Long idRemboursement;

    @Transient
    private PatientDTO patient;

    @Transient
    private RemboursementDTO remboursement;
}
