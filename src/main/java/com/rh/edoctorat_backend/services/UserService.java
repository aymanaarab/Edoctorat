package com.rh.edoctorat_backend.services;

import com.rh.edoctorat_backend.models.Etablissement;
import com.rh.edoctorat_backend.models.Group;
import com.rh.edoctorat_backend.models.Professeur;
import com.rh.edoctorat_backend.models.User;
import com.rh.edoctorat_backend.repositories.EtablissementRepository;
import com.rh.edoctorat_backend.repositories.GroupRepository;
import com.rh.edoctorat_backend.repositories.ProfesseurRepository;
import com.rh.edoctorat_backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProfesseurRepository professeurRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private EtablissementRepository etablissementRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Inject BCryptPasswordEncoder

    public void createUserAndAssignToProfesseur() {
        // Fetch or create User
        User user = userRepository.findByUsername("prof1")
                .orElse(new User()); // If user doesn't exist, create a new one

        // Update user details
        user.setUsername("prof1");
        user.setPassword(passwordEncoder.encode("12345")); // Always update password
        user.setEmail("aymanaarab5122003@gmail.com");
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setPhoneNumber("1234567890");
        user.setAddress("123 Prof Street");
        user.setActive(true);

        // Fetch or create Group
        Group group = groupRepository.findByName("professeur")
                .orElseGet(() -> {
                    Group newGroup = new Group();
                    newGroup.setName("professeur");
                    groupRepository.save(newGroup);
                    return newGroup;
                });

        // Check if the user is already assigned to the group
        boolean isAlreadyAssigned = user.getGroups().stream()
                .anyMatch(g -> g.getId().equals(group.getId()));

        if (!isAlreadyAssigned) {
            // Assign user to Group (ensure set is updated)
            Set<Group> userGroups = new HashSet<>();
            userGroups.add(group);
            user.setGroups(userGroups);
        }

        // Save User (either create or update)
        userRepository.save(user);

        // Fetch or create Etablissement
        Etablissement etablissement = etablissementRepository.findByNomEtablissement("USMBA")
                .orElseGet(() -> {
                    Etablissement newEtablissement = new Etablissement();
                    newEtablissement.setNomEtablissement("USMBA");
                    etablissementRepository.save(newEtablissement);
                    return newEtablissement;
                });

        // Fetch or create Professeur
        Professeur professeur = professeurRepository.findByCin("123456")
                .orElse(new Professeur()); // If professor doesn't exist, create a new one

        // Update Professeur details
        professeur.setCin("123456");
        professeur.setTelProfesseur("0987654321");
        professeur.setPathPhoto("/images/photo.jpg");
        professeur.setGrade("Professor");
        professeur.setNumSOM("SOM123");
        professeur.setNombreEncadrer(5);
        professeur.setNombreProposer(10);
        professeur.setEtablissement(etablissement);
        professeur.setUser(user); // Associate the professor with the updated user

        // Save Professeur (either create or update)
        professeurRepository.save(professeur);

        System.out.println("User and Professeur successfully created or updated.");
    }
}
