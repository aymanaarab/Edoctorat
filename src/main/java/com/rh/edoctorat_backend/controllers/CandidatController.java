package com.rh.edoctorat_backend.controllers;

import java.io.IOException;

import com.rh.edoctorat_backend.config.security.JwtService;
import com.rh.edoctorat_backend.dtos.CandidatDTO;
import com.rh.edoctorat_backend.exceptions.AuthenticationException;
import com.rh.edoctorat_backend.models.User;
import com.rh.edoctorat_backend.repositories.UserRepository;
import com.rh.edoctorat_backend.services.CandidatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartHttpServletRequest;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class CandidatController {
    @Autowired
    private CandidatService candidatService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;



    @GetMapping("/candidat-info/")
    public ResponseEntity<CandidatDTO> getCandidatInfo(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            throw new AuthenticationException("No active session found");
        }

        SecurityContext securityContext = (SecurityContext) session.getAttribute("SPRING_SECURITY_CONTEXT");
        if (securityContext == null || securityContext.getAuthentication() == null) {
            throw new AuthenticationException("No authentication found in session");
        }

        String username = securityContext.getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return ResponseEntity.ok(candidatService.getCandidatInfo(user.getId()));
    }

    // ------------------- get candidat by id -----------------------------------------

    @GetMapping("/get-candidat-profile/{id}/")
    public ResponseEntity<CandidatDTO> getCandidatProfile(@PathVariable Long id) {
        return ResponseEntity.ok(candidatService.getCandidatProfile(id));
    }

    // --------------- update candidat info ---------------------------------------------

    @PutMapping("/candidat-info/")
    public ResponseEntity<CandidatDTO> updateCandidatInfo(MultipartHttpServletRequest request) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            throw new AuthenticationException("No active session found");
        }

        SecurityContext securityContext = (SecurityContext) session.getAttribute("SPRING_SECURITY_CONTEXT");
        if (securityContext == null || securityContext.getAuthentication() == null) {
            throw new AuthenticationException("No authentication found in session");
        }

        String username = securityContext.getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return ResponseEntity.ok(candidatService.updateCandidatInfo(request,user.getId()));

    }
}