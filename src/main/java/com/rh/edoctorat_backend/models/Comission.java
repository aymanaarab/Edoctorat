package com.rh.edoctorat_backend.models;


import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.time.LocalTime;
import java.util.List;

@Entity

@Data
public class Comission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Date dateComision;

    @Column(length = 255, nullable = false)
    private String lieu;

    @Column(nullable = false)
    private LocalTime heure;

    @ManyToOne
    @JoinColumn(name = "labo_id", nullable = false, referencedColumnName = "id")
    private Laboratoire laboratoire;

    @OneToMany(mappedBy = "comission")
    private List<ComissionProfesseur> comissionProfesseurs;


}
