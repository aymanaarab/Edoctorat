package com.rh.edoctorat_backend.dtos;

import lombok.Data;

import java.util.Set;

@Data
public class AuthDirecteurDePole {
    private String access;
    private String refresh;
    private String email;
    private String nom;
    private String prenom;
    private Set<String> groups;
    private String pathPhoto;
    private int nombreProposer;
    private int nombreEncadrer;
    private String grade;
}
