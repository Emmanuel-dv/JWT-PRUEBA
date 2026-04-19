package org.iesbelen.jwt.services;

import lombok.RequiredArgsConstructor;
import org.iesbelen.jwt.models.dtos.AuthResponse;
import org.iesbelen.jwt.models.dtos.LoginRequest;
import org.iesbelen.jwt.models.entities.User;
import org.iesbelen.jwt.repositories.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(LoginRequest request) {
        // 1. Spring Security verifica el usuario y contraseña
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // 2. Si llega aquí, el login es correcto. Buscamos al usuario.
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow();

        // 3. Generamos el token para ese usuario
        String jwtToken = jwtService.generateToken(user);

        // 4. Se lo devolvemos envuelto en el DTO
        return AuthResponse.builder()
                .token(jwtToken)
                .build();
    }
}
