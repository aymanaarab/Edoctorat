package com.rh.edoctorat_backend.models;

import jakarta.persistence.*;
import lombok.*;

@Entity()
@Data
public class Pays {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private String nom;
  

}