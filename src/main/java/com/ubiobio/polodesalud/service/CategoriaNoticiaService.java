package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.CategoriaNoticia;
import com.ubiobio.polodesalud.repository.CategoriaNoticiaRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaNoticiaService {
    @Autowired
    private CategoriaNoticiaRepository categoriaNoticiaRepository;

    public List<CategoriaNoticia> obtenerTodas() {
        return categoriaNoticiaRepository.findAll();
    }

    public Optional<CategoriaNoticia> findById(Integer categoria) {
        return Optional.of(categoriaNoticiaRepository.findById(categoria).get());
    }
}
