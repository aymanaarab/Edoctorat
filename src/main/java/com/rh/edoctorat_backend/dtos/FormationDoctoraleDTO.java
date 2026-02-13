package com.rh.edoctorat_backend.dtos;

import lombok.Data;
import java.time.LocalDate;

@Data
public class FormationDoctoraleDTO {
    private Long id;
    private String pathImage;
    private String initiale;
    private String titre;
    private String axeDeRecherche;
    private LocalDate dateAccreditation;
    private String cedName;  // Only the name of Ced
    private String etablissementName; // Only the name of Etablissement
}
