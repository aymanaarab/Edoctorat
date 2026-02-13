package com.rh.edoctorat_backend.mappers;

import com.rh.edoctorat_backend.dtos.CandidatDTO;
import com.rh.edoctorat_backend.models.Candidat;
import org.springframework.stereotype.Component;

@Component
public class CandidatMapper {
    
    public CandidatDTO toDto(Candidat candidat) {
        CandidatDTO dto = new CandidatDTO();
        dto.setId(candidat.getId());
        dto.setCne(candidat.getCne());
        dto.setPays(candidat.getPays());
        dto.setNom(candidat.getUser().getFirstName());
        dto.setPrenom(candidat.getUser().getLastName());
        dto.setEmail(candidat.getUser().getEmail());
        dto.setCin(candidat.getCin());
        dto.setNomCandidatAr(candidat.getNomCandidatAr());
        dto.setPrenomCandidatAr(candidat.getPrenomCandidatAr());
        dto.setAdresse(candidat.getAdresse());
        dto.setAdresseAr(candidat.getAdresseAr());
        dto.setSexe(candidat.getSexe());
        dto.setVilleDeNaissance(candidat.getVilleDeNaissance());
        dto.setVilleDeNaissanceAr(candidat.getVilleDeNaissanceAr());
        dto.setVille(candidat.getVille());
        dto.setDateDeNaissance(candidat.getDateDeNaissance());
        dto.setTypeDeHandiCape(candidat.getTypeDeHandicape());
        dto.setAcademie(candidat.getAcademie());
        dto.setTelCandidat(candidat.getTelCandidat());
        dto.setPathCv(candidat.getPathCv());
        dto.setPathPhoto(candidat.getPathPhoto());
        dto.setEtatDossier(candidat.getEtatDossier()); 
        dto.setSituation_familiale(candidat.getSituation_familiale());
        dto.setFonctionnaire(candidat.getFonctionnaire() != null ? 
            candidat.getFonctionnaire().toString() : null);
        
        return dto;
    }

    public Candidat toEntity(CandidatDTO dto) {
        Candidat candidat = new Candidat();
        candidat.setId(dto.getId());
        candidat.setCne(dto.getCne());
        candidat.setCin(dto.getCin());
        candidat.setPays(dto.getPays());
        candidat.setNomCandidatAr(dto.getNomCandidatAr());
        candidat.setPrenomCandidatAr(dto.getPrenomCandidatAr());
        candidat.setAdresse(dto.getAdresse());
        candidat.setAdresseAr(dto.getAdresseAr());
        candidat.setSexe(dto.getSexe());
        candidat.setVilleDeNaissance(dto.getVilleDeNaissance());
        candidat.setVilleDeNaissanceAr(dto.getVilleDeNaissanceAr());
        candidat.setVille(dto.getVille());
        candidat.setDateDeNaissance(dto.getDateDeNaissance());
        candidat.setTypeDeHandicape(dto.getTypeDeHandiCape());
        candidat.setAcademie(dto.getAcademie());
        candidat.setTelCandidat(dto.getTelCandidat());
        candidat.setPathCv(dto.getPathCv());
        candidat.setPathPhoto(dto.getPathPhoto());
        candidat.setEtatDossier(dto.getEtatDossier()); // Direct assignment since both are Integer
        candidat.setSituation_familiale(dto.getSituation_familiale());
        if (dto.getFonctionnaire() != null) {
            candidat.setFonctionnaire(dto.getFonctionnaire());
        }
        
        return candidat;
    }
}