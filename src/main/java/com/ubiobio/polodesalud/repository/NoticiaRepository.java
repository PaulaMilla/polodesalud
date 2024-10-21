package com.ubiobio.polodesalud.repository;

import com.ubiobio.polodesalud.model.Noticia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoticiaRepository extends JpaRepository<Noticia, Integer> {
}
