package org.iesbelen.jwt.utils;

import lombok.RequiredArgsConstructor;
import org.iesbelen.jwt.models.entities.User;
import org.iesbelen.jwt.models.enums.Role;
import org.iesbelen.jwt.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // 1. Comprobamos si ya existe el usuario para no duplicarlo
        if (userRepository.findByEmail("alumno@iesbelen.org").isEmpty()) {

            // 2. Creamos el usuario usando el patrón Builder de Lombok
            User admin = User.builder()
                    .email("alumno@iesbelen.org")
                    .password(passwordEncoder.encode("password123")) // IMPORTANTE: Cifrar la clave
                    .role(Role.USER)
                    .build();

            // 3. Guardamos en MySQL
            userRepository.save(admin);

            System.out.println("--------------------------------------------------");
            System.out.println("USUARIO DE PRUEBA CREADO:");
            System.out.println("Email: alumno@iesbelen.org");
            System.out.println("Password: password123 (guardada como hash BCrypt)");
            System.out.println("--------------------------------------------------");
        }
    }
}
