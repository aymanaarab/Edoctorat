package com.rh.edoctorat_backend.mappers;

import com.rh.edoctorat_backend.dtos.FormationDoctoraleDTO;
import com.rh.edoctorat_backend.models.FormationDoctorale;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FormationDoctoraleMapper {
    public FormationDoctoraleDTO toDTO(FormationDoctorale formation) {
        FormationDoctoraleDTO dto = new FormationDoctoraleDTO();
        dto.setId(formation.getId());
        dto.setPathImage(formation.getPathImage());
        dto.setInitiale(formation.getInitiale());
        dto.setTitre(formation.getTitre());
        dto.setAxeDeRecherche(formation.getAxeDeRecherche());
        dto.setDateAccreditation(formation.getDateAccreditation());
        dto.setCedName(formation.getCed() != null ? formation.getCed().getName() : null);
        dto.setEtablissementName(formation.getEtablissement() != null ? formation.getEtablissement().getNomEtablissement() : null);
        return dto;
    }

    public List<FormationDoctoraleDTO> toDTOList(List<FormationDoctorale> formations) {
        return formations.stream().map(this::toDTO).collect(Collectors.toList());
    }
}
