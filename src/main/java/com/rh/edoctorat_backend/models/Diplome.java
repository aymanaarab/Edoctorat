package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data 
public class Diplome {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String intituler;
    private String type;
    private String dateCommission;
    private String mention;
    private String pays;
    private String etablissement;
    private String specialite;
    private String ville;
    private String province;
    private Double moyen_generale;

    @ManyToOne
    @JoinColumn(name = "candidat_id")
    private Candidat candidat;

    @OneToMany(mappedBy = "diplome", cascade = CascadeType.ALL)
    private List<Annexe> annexes;
    

}
