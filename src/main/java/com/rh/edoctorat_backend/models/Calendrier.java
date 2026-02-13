package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;



@Entity()
@Data
public class Calendrier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String name;

    @Column(nullable = false)
    private Date dateDebut;

    @Column(nullable = false)
    private Date dateFin;

    @Column(nullable = false, length = 50)
    private String pour;

    @Column(nullable = false, length = 50)
    private String type; // Ajoutez cette propriété
}



