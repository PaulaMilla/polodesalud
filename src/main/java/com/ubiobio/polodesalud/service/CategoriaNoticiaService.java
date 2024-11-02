package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.CategoriaNoticia;
import com.ubiobio.polodesalud.repository.CategoriaNoticiaRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaNoticiaService {
    @Autowired
    private CategoriaNoticiaRepository categoriaNoticiaRepository;

    public List<CategoriaNoticia> obtenerTodas() {
        return categoriaNoticiaRepository.findAll();
    }

    public CategoriaNoticia findById(Integer categoria) {
        return categoriaNoticiaRepository.findById(categoria).get();
    }
}
