package com.ubiobio.polodesalud.repository;

import com.ubiobio.polodesalud.model.Noticia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface NoticiaRepository extends JpaRepository<Noticia, Integer> {


    @Modifying
    @Query("DELETE FROM Noticia n WHERE n.titulo = :titulo")
    void eliminarPorTitulo(@Param("titulo") String titulo);

    @Query("from Noticia n order by n.fcNoticias desc")
    List<Noticia> listarPorOrden();

    Optional<Noticia> findByTitulo(String titulo);
}
