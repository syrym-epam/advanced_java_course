package com.advanced.mvc.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.advanced.mvc.entity.AppUser;
import com.advanced.mvc.repository.AppUserRepository;

import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedUsers(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            createIfMissing(userRepository, passwordEncoder,
                    "viewer@example.com", "Password123!", Set.of("VIEW_INFO"));
            createIfMissing(userRepository, passwordEncoder,
                    "admin@example.com", "Password123!", Set.of("VIEW_INFO", "VIEW_ADMIN"));
            createIfMissing(userRepository, passwordEncoder,
                    "standard@example.com", "Password123!", Set.of("STANDARD"));
        };
    }

    private void createIfMissing(AppUserRepository repo, PasswordEncoder encoder,
                                 String email, String rawPassword, Set<String> permissions) {
        if (repo.findByEmailIgnoreCase(email).isEmpty()) {
            AppUser user = new AppUser();
            user.setEmail(email);
            user.setPasswordHash(encoder.encode(rawPassword));
            user.setPermissions(permissions);
            repo.save(user);
        }
    }
}