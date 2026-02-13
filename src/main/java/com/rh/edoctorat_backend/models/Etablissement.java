package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data 
public class Etablissement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtablissement;
    private String nomEtablissement;
   
    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL)
    private List<Laboratoire> laboratoires;

    @OneToMany(mappedBy = "etablissement")
    private List<FormationDoctorale> formationDoctorales;
}
