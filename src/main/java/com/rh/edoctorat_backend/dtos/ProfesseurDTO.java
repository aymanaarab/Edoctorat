package com.rh.edoctorat_backend.dtos;
import com.rh.edoctorat_backend.models.Professeur;
import lombok.Data;
@Data
public class ProfesseurDTO {
    private Long id;
 private  String nom ;
 private String prenom ;


    public static ProfesseurDTO fromProfesseur(Professeur professeur) {
        if (professeur == null) {
            return null;
        }
        ProfesseurDTO dto = new ProfesseurDTO();
        dto.setId(professeur.getId());
        dto.setNom(professeur.getUser() != null ? professeur.getUser().getFirstName() : null);
        dto.setPrenom(professeur.getUser() != null ? professeur.getUser().getLastName() : null);
        return dto;
    }
}
