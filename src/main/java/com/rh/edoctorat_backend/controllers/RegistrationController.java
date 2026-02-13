package com.rh.edoctorat_backend.controllers;

import com.rh.edoctorat_backend.dtos.PreRegistrationDTO;
import com.rh.edoctorat_backend.dtos.RegistrationDTO;
import com.rh.edoctorat_backend.services.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RegistrationController {
    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/confirm-email/")
    public ResponseEntity<?> preRegister(@RequestBody PreRegistrationDTO dto) {
        registrationService.preRegister(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/verify-token/")
    public ResponseEntity<PreRegistrationDTO> verifyToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        PreRegistrationDTO dto = registrationService.verifyToken(token);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/register/candidat/")
    public ResponseEntity<?> register(@RequestBody RegistrationDTO dto) {

        registrationService.registerUser(dto);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Account created successfully");
        return ResponseEntity.ok(response);
    }
}