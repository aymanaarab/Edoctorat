package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data 
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public Date dateDisposeDossier;
    public String remarque;
    public boolean valider;
  
    @ManyToOne
    @JoinColumn(name = "candidat_id", nullable = false)
    private Candidat candidat_inscription;

    @ManyToOne
    @JoinColumn(name = "sujet_id", nullable = false)
    public Sujet sujet;
}
