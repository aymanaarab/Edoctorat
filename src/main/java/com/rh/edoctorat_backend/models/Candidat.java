package com.rh.edoctorat_backend.models;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "candidat")
public class Candidat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cne;
    private String cin;
    private String nomCandidatAr;
    private String prenomCandidatAr;
    private String adresse;
    private String adresseAr;
    private String sexe;
    private String villeDeNaissance;
    private String academie;
    private String villeDeNaissanceAr;
    private String ville;
    private String dateDeNaissance;
    private String typeDeHandicape;
    private String residence;
    private String telCandidat;
    
    @Column(name = "path_cv")
    private String pathCv;

    @Column(name = "path_photo")
    private String pathPhoto;
    private Integer etatDossier;
    private String situation_familiale;
    private String pays;

  
    
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    private String fonctionnaire;

}
