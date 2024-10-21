package com.ubiobio.polodesalud.repository;

import com.ubiobio.polodesalud.model.CategoriaProyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaProyectoRepository extends JpaRepository<CategoriaProyecto, Integer> {
    // Métodos personalizados (si es necesario)
}
