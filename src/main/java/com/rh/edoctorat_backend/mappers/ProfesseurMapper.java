package com.rh.edoctorat_backend.mappers;

import com.rh.edoctorat_backend.dtos.ProfesseurDTO;
import com.rh.edoctorat_backend.models.Professeur;

import java.util.List;
import java.util.stream.Collectors;

public class ProfesseurMapper {

    // Convert single Professeur -> ProfesseurDTO
    public static ProfesseurDTO toDTO(Professeur professeur) {
        if (professeur == null) {
            return null;
        }
        ProfesseurDTO dto = new ProfesseurDTO();
        dto.setId(professeur.getId());
        dto.setNom(professeur.getUser() != null ? professeur.getUser().getFirstName() : null);
        dto.setPrenom(professeur.getUser() != null ? professeur.getUser().getLastName() : null);
        return dto;
    }

    // Convert List<Professeur> -> List<ProfesseurDTO>
    public static List<ProfesseurDTO> toDTOList(List<Professeur> professeurs) {
        return professeurs.stream().map(ProfesseurMapper::toDTO).collect(Collectors.toList());
    }
}
