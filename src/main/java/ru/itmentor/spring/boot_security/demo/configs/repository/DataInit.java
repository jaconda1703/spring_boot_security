package ru.itmentor.spring.boot_security.demo.configs.repository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.itmentor.spring.boot_security.demo.configs.model.Role;
import ru.itmentor.spring.boot_security.demo.configs.model.User;

import java.util.Set;

@Component
public class DataInit implements CommandLineRunner {
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;
    private final UserRepository userRepo;

    public DataInit(RoleRepository roleRepo, PasswordEncoder encoder, UserRepository userRepo) {
        this.roleRepo = roleRepo;
        this.encoder = encoder;
        this.userRepo = userRepo;
    }

    @Override
    public void run(String... args) {

        Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                .orElseGet(() -> {
                    Role r = new Role();
                    r.setName("ROLE_ADMIN");
                    return roleRepo.save(r);
                        });

        Role userRole = roleRepo.findByName("ROLE_USER")
                .orElseGet(() -> {
                    Role r = new Role();
                    r.setName("ROLE_USER");
                    return roleRepo.save(r);
                });

        if (userRepo.findByUsername("user").isEmpty()) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(encoder.encode("user"));
            user.setRoles(Set.of(userRole));
            userRepo.save(user);
        }

        if (userRepo.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin"));
            admin.setRoles(Set.of(adminRole, userRole));
            userRepo.save(admin);
        }
    }
}
