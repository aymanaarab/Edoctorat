package com.rh.edoctorat_backend.models;


import jakarta.persistence.*;
import lombok.Data;



@Entity() 
@Data 
public class ComissionProfesseur {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "comission_id", nullable = false)
    private Comission comission;

    @ManyToOne
    @JoinColumn(name = "professeur_id", nullable = false)
    private Professeur professeur;



}


