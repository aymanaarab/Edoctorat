package com.rh.edoctorat_backend.dtos;

import lombok.Data;

import java.util.Set;

@Data
public class UserInfo {
  private String access;
  private String refresh;
  private String nom;
  private String prenom;
  private String email;
  private Set<String> pathPhoto;
  private Set<String> groups;
}