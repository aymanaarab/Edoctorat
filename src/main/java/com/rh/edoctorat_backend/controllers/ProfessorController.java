package com.rh.edoctorat_backend.controllers;

import com.rh.edoctorat_backend.dtos.ProfesseurDTO;
import com.rh.edoctorat_backend.dtos.ProfesseurResponseDTO;
import com.rh.edoctorat_backend.models.FormationDoctorale;
import com.rh.edoctorat_backend.services.ProfesseurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class ProfessorController {
    @Autowired
    private ProfesseurService professeurService;

    // Endpoint pour récupérer les formations doctorales
    @GetMapping("/formation-doctorale/")
    public ResponseEntity<List<FormationDoctorale>> getFormationDoctorales() {
        List<FormationDoctorale> formations = professeurService.getFormationDoctorales();
        return ResponseEntity.ok(formations);
    }

    // Endpoint pour récupérer les professeurs
    @GetMapping("/get-professeurs/")
    public ResponseEntity<ProfesseurResponseDTO> getProfesseurs() {
        List<ProfesseurDTO> professeurs = professeurService.getProfesseurs();
        ProfesseurResponseDTO response = new ProfesseurResponseDTO(professeurs.size(), null, null, professeurs);
        return ResponseEntity.ok(response);
    }

    // Endpoint pour récupérer tous les sujets
//    @GetMapping("/sujets")
//    public ResponseEntity<List<Sujet>> getSujets() {
//        List<Sujet> sujets = profOperationsServices.getSujets();
//        return ResponseEntity.ok(sujets);
//    }

    // Endpoint pour récupérer un sujet par ID
//    @GetMapping("/sujets/{id}")
//    public ResponseEntity<Sujet> getSujet(@PathVariable Long id) {
//        Sujet sujet = profOperationsServices.getSujet(id);
//        return (sujet != null) ? ResponseEntity.ok(sujet) : ResponseEntity.notFound().build();
//    }

    // Endpoint pour ajouter un sujet
//    @PostMapping("/sujets")
//    public ResponseEntity<Sujet> addSujet(@RequestBody Sujet sujet) {
//        Sujet newSujet = profOperationsServices.addSujet(sujet);
//        return ResponseEntity.status(201).body(newSujet);
//    }

    // Endpoint pour supprimer un sujet
//    @DeleteMapping("/sujets/{id}")
//    public ResponseEntity<Void> deleteSujet(@PathVariable Long id) {
//        profOperationsServices.deleteSujet(id);
//        return ResponseEntity.ok().build();
//    }

    // Endpoint pour mettre à jour un sujet
//    @PutMapping("/sujets/{id}")
//    public ResponseEntity<Sujet> updateSujet(@PathVariable Long id, @RequestBody Sujet sujet) {
//        Sujet updatedSujet = profOperationsServices.updateSujet(id, sujet);
//        return (updatedSujet != null) ? ResponseEntity.ok(updatedSujet) : ResponseEntity.notFound().build();
//    }

    // Endpoint pour récupérer les commissions
//    @GetMapping("/participant")
//    public ResponseEntity<List<Postuler>> getCommissions() {
//        List<Postuler> commissions = profOperationsServices.getCommissions();
//        return ResponseEntity.ok(commissions);
//    }

    // Endpoint pour récupérer les résultats
//    @GetMapping("/examiner")
//    public ResponseEntity<List<Inscription>> getResultats() {
//        List<Inscription> resultats = profOperationsServices.getResultats();
//        return ResponseEntity.ok(resultats);
//    }

    // Endpoint pour récupérer les inscrits
//    @GetMapping("/inscrits")
//    public ResponseEntity<List<Inscription>> getMesInscrits() {
//        List<Inscription> inscrits = profOperationsServices.getMesInscrits();
//        return ResponseEntity.ok(inscrits);
//    }

}
