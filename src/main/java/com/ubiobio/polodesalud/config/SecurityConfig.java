package com.ubiobio.polodesalud.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desactiva CSRF si no usas formularios
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/noticia/**","proyecto/**").permitAll() // Permite acceso público a esta ruta
                        .anyRequest().authenticated() // Requiere autenticación para las demás rutas
                )
                .httpBasic(httpBasic -> {}); // Configura HTTP Basic (sin parámetros adicionales)
        return http.build();
    }
}