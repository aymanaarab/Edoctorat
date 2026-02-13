package com.rh.edoctorat_backend.dtos;


import lombok.Data;

import java.util.Set;

@Data
public class UserInfoResponse {
  private String email;
  private String nom;
  private String prenom;
  private Set<String> pathPhoto;
  private Set<String> groups;
  private String phoneNumber;
  private String address;
  private boolean isActive;
}