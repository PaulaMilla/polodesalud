package com.ubiobio.polodesalud;

import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class paswordUpdater {
    @Autowired
    private CreadorContenidoRepository creadorContenidoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void updatePasswords() {
        List<CreadorContenido> usuarios = creadorContenidoRepository.findAll();
        for (CreadorContenido usuario : usuarios) {
            // Verifica si la contraseña no está codificada
            if (!usuario.getContrasena().startsWith("$2a$")) {
                usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
                creadorContenidoRepository.save(usuario);
            }
        }
    }
}
