package com.rh.edoctorat_backend.models;


import jakarta.persistence.*;
import lombok.Data;



@Entity() 
@Data 
public class Notification {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private String type;

  
    @ManyToOne
    @JoinColumn(name = "candidat_id", nullable = false)
    private Candidat candidat_notification;

    @ManyToOne
    @JoinColumn(name = "commission_id", nullable = false)
    public Comission commission_notification;

    @ManyToOne
    @JoinColumn(name = "sujet_id", nullable = false)
    public Sujet sujet_notification;




}


