package com.ubiobio.polodesalud.repository;
import com.ubiobio.polodesalud.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Integer> {
    Optional<Proyecto> findByTitulo(String titulo);

    @Modifying
    @Query("DELETE FROM Proyecto n WHERE n.titulo = :titulo")
    void eliminarPorTitulo(@Param("titulo") String titulo);
}
