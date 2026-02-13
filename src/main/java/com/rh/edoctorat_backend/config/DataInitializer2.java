//package com.rh.edoctorat_backend.config;
//
//import com.rh.edoctorat_backend.services.UserService;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//public class DataInitializer implements CommandLineRunner {
//
//    @Autowired
//    private UserService userService;
//
//    @Override
//    @Transactional
//    public void run(String... args) throws Exception {
//        // Initialize the user and professor when the application starts
//        userService.createUserAndAssignToProfesseur();
//    }
//}