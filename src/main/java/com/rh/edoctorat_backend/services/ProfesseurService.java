package com.rh.edoctorat_backend.services;

import com.rh.edoctorat_backend.dtos.ProfesseurDTO;
import com.rh.edoctorat_backend.mappers.ProfesseurMapper;
import com.rh.edoctorat_backend.models.FormationDoctorale;
import com.rh.edoctorat_backend.repositories.FormationDoctoralRepository;
import com.rh.edoctorat_backend.repositories.ProfesseurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfesseurService {

    @Autowired
    private final ProfesseurRepository professeurRepository;

    @Autowired
    private FormationDoctoralRepository formationDoctoraleRepository;

    @Autowired
    public ProfesseurService(ProfesseurRepository professeurRepository) {
        this.professeurRepository = professeurRepository;
    }
    public List<ProfesseurDTO> getProfesseurs() {
        return professeurRepository.findAll().stream()
                .map(ProfesseurMapper::toDTO) // Convert Professeur -> ProfesseurDTO
                .collect(Collectors.toList());
    }

    public List<FormationDoctorale> getFormationDoctorales() {
        return formationDoctoraleRepository.findAll();
    }
}



//    public ProfesseurDTO getProfesseur(Long id) {
//        Optional<Professeur> professeur = professeurRepository.findById(id);
//        return professeur.map(professeurMapper::professeurToProfesseurDTO).orElse(null);
//    }
//
//    public ProfesseurDTO createProfesseur(ProfesseurDTO professeurDTO){
//        Professeur professeur = professeurMapper.professeurDTOToProfesseur(professeurDTO);
//        return   professeurMapper.professeurToProfesseurDTO(professeurRepository.save(professeur));
//    }
