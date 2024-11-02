package com.ubiobio.polodesalud.repository;

import com.ubiobio.polodesalud.model.Noticia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface NoticiaRepository extends JpaRepository<Noticia, Integer> {
    @Modifying
    @Query("DELETE FROM Noticia n WHERE n.titulo = :titulo")
    void eliminarPorTitulo(@Param("titulo") String titulo);
}
