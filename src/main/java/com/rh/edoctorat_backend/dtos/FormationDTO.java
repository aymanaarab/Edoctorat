package com.rh.edoctorat_backend.dtos;

import com.rh.edoctorat_backend.models.FormationDoctorale;
import com.rh.edoctorat_backend.models.Professeur;
import lombok.Data;

@Data
public class FormationDTO {
    private Long id;
    private String titre;
    public static FormationDoctorale fromFormation(FormationDoctorale formationDoctorale) {
        if (formationDoctorale == null) {
            return null;
        }
        FormationDoctorale dto = new FormationDoctorale();
        dto.setId(formationDoctorale.getId());
        dto.setTitre(formationDoctorale.getTitre());
       return dto;
    }

}