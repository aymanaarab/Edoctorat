package com.rh.edoctorat_backend.dtos;

import lombok.Data;

import java.util.Set;

@Data
public class AuthProf {
    private String access;
    private String refresh;
    private String email;
    private Set<String> groups;
    private String nom;
    private String prenom;
    private Set<String> pathPhoto;
    private String grade;
    private Integer nombreProposer;
    private Integer nombreEncadrer;
}
