package com.ubiobio.polodesalud.config;

import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.service.CreadorContenidoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final CreadorContenidoService creadorContenidoService;

    public SecurityConfig(CreadorContenidoService creadorContenidoService) {
        this.creadorContenidoService = creadorContenidoService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/admin/**").hasRole("ADMIN") // Solo accesible para administradores
                        .anyRequest().permitAll() // Otras rutas son públicas
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/admin/adminPage")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Codificación de contraseñas
    }
    @Bean
    public UserDetailsService userDetailsService(CreadorContenidoService creadorContenidoService) {
        return correo -> {
            CreadorContenido creador = creadorContenidoService.getCreadorByCorreo(correo)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con correo: " + correo));
            return User.withUsername(creador.getCorreo())
                    .password(creador.getContrasena())
                    .roles("ADMIN") // Ajusta el rol según tu implementación
                    .build();
        };
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}