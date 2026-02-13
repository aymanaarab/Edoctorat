package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Laboratoire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomLaboratoire;
    private String description;
    private String pathImage;
    private String initial;
    private String ced_id;
    private String directeur_id;


    @ManyToOne
    @JoinColumn(name = "etablissement_id", referencedColumnName = "idEtablissement", nullable = false)
    private Etablissement etablissement;

    @OneToMany(mappedBy = "laboratoire", cascade = CascadeType.ALL)
    private List<Professeur> professeurs;
}
