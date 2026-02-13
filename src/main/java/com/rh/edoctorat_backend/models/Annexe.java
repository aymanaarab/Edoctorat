package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

//cree bye jad et houssine
@Entity
@Data 
public class Annexe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;
    private String pathFile;
    
    @ManyToOne
    @JoinColumn(name = "diplome_id")
    private Diplome diplome;

}