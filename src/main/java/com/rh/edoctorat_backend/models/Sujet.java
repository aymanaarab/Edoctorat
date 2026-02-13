package com.rh.edoctorat_backend.models;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Sujet {
  @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titre", nullable = false, length = 255)
    private String titre;

    @Column(name = "description", nullable = true, columnDefinition = "TEXT")
    private String description;

    @Column(name = "publier", nullable = false)
    private Boolean publier;

    @ManyToOne
    @JoinColumn(name = "professeur_id", nullable = false)
    private Professeur professeur;

    @ManyToOne
    @JoinColumn(name = "coDirecteur_id", nullable = true)
    private Professeur coDirecteur;

    //formationDoctorale
    @ManyToOne
    @JoinColumn(name = "formationDoctorale_id", nullable = false)
    private FormationDoctorale formationDoctorale;

    // postuler
    @OneToMany(mappedBy = "sujet", cascade = CascadeType.ALL)
    private List<Postuler> postules;

    // inscription
    @OneToMany(mappedBy = "sujet", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions;

    // notification
    @OneToMany(mappedBy = "sujet_notification", cascade = CascadeType.ALL)
    private List<Notification> notifications;

    // examiner
    @OneToMany(mappedBy = "sujet", cascade = CascadeType.ALL)
    private List<Examiner> examiners;

  // Getter pour "publie"
  public boolean isPublie() {
    return publier;
  }

  // Setter pour "publie"
  public void setPublie(boolean publie) {
    this.publier = publie;
  }
}