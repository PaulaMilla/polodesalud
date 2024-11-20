package com.ubiobio.polodesalud.repository;

import com.ubiobio.polodesalud.model.CreadorContenido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface CreadorContenidoRepository extends JpaRepository<CreadorContenido, Integer> {
    Optional<CreadorContenido> findByCorreo(String correo); // Buscar por correo (usuario único)
}