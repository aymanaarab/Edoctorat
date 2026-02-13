package com.rh.edoctorat_backend.config;

import com.rh.edoctorat_backend.models.Group;
import com.rh.edoctorat_backend.models.User;
import com.rh.edoctorat_backend.repositories.GroupRepository;
import com.rh.edoctorat_backend.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder bCryptPasswordEncoder;
    private final GroupRepository authGroupRepository;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder, GroupRepository authGroupRepository) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = passwordEncoder;
        this.authGroupRepository = authGroupRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Insert directeur_pole user
        if (!userRepository.findByEmail("aymenfreelancer@gmail.com").isPresent()) {
            User user = new User();
            user.setFirstName("Aymen");
            user.setLastName("Freelancer");
            user.setUsername("Aymen Freelancer");
            user.setEmail("aymenfreelancer@gmail.com");
            user.setPassword(bCryptPasswordEncoder.encode("directeur_pole_password")); // Set a secure password
            user.setActive(true);
            user.setStaff(false);

            if (user.getGroups() == null) {
                user.setGroups(new HashSet<>());
            }

            Group group = authGroupRepository.findByName("directeur_pole")
                    .orElseGet(() -> {
                        Group newGroup = new Group();
                        newGroup.setName("directeur_pole");
                        authGroupRepository.save(newGroup);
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

            userRepository.save(user);
            System.out.println("directeur_pole user created!");
        }
    }
}