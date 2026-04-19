package org.iesbelen.jwt.configuration;

import lombok.RequiredArgsConstructor;
import org.iesbelen.jwt.utils.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/*
 * Es el cerebro de la seguridad donde le decimos a Spring que ignore el manejo de sesiones
 * tradicional (porque usamos JWT) y que pase todas las peticiones por tu nuevo filtro.
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Deshabilitamos CSRF porque no usamos cookies/sesiones
                .csrf(csrf -> csrf.disable())

                // 2. Configuramos qué rutas son públicas y cuáles privadas
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**").permitAll() // Login y Registro son públicos
                        .anyRequest().authenticated()                  // El resto requiere JWT
                )

                // 3. La sesión debe ser STATELESS (sin estado)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // 4. Indicamos el proveedor de autenticación
                .authenticationProvider(authenticationProvider)

                // 5. AÑADIMOS TU FILTRO antes del filtro por defecto de Spring
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
