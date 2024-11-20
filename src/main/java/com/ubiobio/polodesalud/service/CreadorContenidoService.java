package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreadorContenidoService {

    @Autowired
    private CreadorContenidoRepository creadorContenidoRepository;
    private PasswordEncoder passwordEncoder;

    // Guardar un nuevo CreadorContenido con contraseña codificada
    public CreadorContenido saveCreador(CreadorContenido creadorContenido) {
        creadorContenido.setContrasena(passwordEncoder.encode(creadorContenido.getContrasena())); // Codificar contraseña
        return creadorContenidoRepository.save(creadorContenido);
    }

    // Obtener un CreadorContenido por correo
    public Optional<CreadorContenido> getCreadorByCorreo(String correo) {
        return creadorContenidoRepository.findByCorreo(correo);
    }

    // Métodos existentes
    public List<CreadorContenido> getAllCreadores() {
        return creadorContenidoRepository.findAll();
    }

    public Optional<CreadorContenido> getCreadorById(Integer id) {
        return creadorContenidoRepository.findById(id);
    }

    public CreadorContenido updateCreador(CreadorContenido creadorContenido) {
        if (creadorContenidoRepository.existsById(creadorContenido.getId_user())) {
            return creadorContenidoRepository.save(creadorContenido);
        } else {
            throw new IllegalArgumentException("El creador de contenido con ID " + creadorContenido.getId_user() + " no existe.");
        }
    }

    public void deleteCreador(Integer id) {
        if (creadorContenidoRepository.existsById(id)) {
            creadorContenidoRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("El creador de contenido con ID " + id + " no existe.");
        }
    }

    public CreadorContenido findById(Integer creadorN) {
        return creadorContenidoRepository.findById(creadorN).get();
    }
}