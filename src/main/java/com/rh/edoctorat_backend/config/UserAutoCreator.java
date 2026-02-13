package com.rh.edoctorat_backend.config;

import com.rh.edoctorat_backend.models.User;
import com.rh.edoctorat_backend.repositories.UserRepository;
import com.rh.edoctorat_backend.services.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
public class UserAutoCreator implements CommandLineRunner {


    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder bCryptPasswordEncoder;
    public UserAutoCreator(UserRepository userRepository, PasswordEncoder passwordEncoder , UserService userService) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = passwordEncoder;
        this.userService = userService ;
    }

    @Override
    public void run(String... args){
        if (!userRepository.findByEmail("scolarite@gmail.com").isPresent()) {
            User user = new User();
            user.setFirstName("scoolarite");
            user.setLastName("scolarite");
            user.setEmail("scolarite@gmail.com");
            user.setPassword(bCryptPasswordEncoder.encode("12345"));
            user.setActive(true);
            user.setUsername(user.getFirstName() + " " +user.getLastName());
            user.setStaff(true);

            userRepository.save(user);
            System.out.println("user scolarite created! sucessfully");
        }
    }
}