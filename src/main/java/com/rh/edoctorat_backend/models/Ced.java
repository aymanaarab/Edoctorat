package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ced {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255, nullable = false)
    private String name;

    @OneToOne
    @JoinColumn(name = "directeur_id", nullable = true)
    private Professeur directeur;
}


