package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data 
public class Postuler {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public String pathFile;
    private boolean validé; // Exemple de champ pour la validation

    @ManyToOne
    @JoinColumn(name = "candidat_id", nullable = false)
    private Candidat candidat_postuler;

    @ManyToOne
    @JoinColumn(name = "sujet_id", nullable = false)
    public Sujet sujet;

    public boolean isValidé() {
        return validé;
    }

    public void setValidé(boolean validé) {
        this.validé = validé;
    }
}
