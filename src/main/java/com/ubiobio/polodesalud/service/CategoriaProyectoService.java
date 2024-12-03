package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.CategoriaProyecto;
import com.ubiobio.polodesalud.repository.CategoriaProyectoRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaProyectoService {
    @Autowired
    private CategoriaProyectoRepository categoriaProyectoRepository;

    public List<CategoriaProyecto> obtenerTodas() {
        return categoriaProyectoRepository.findAll();
    }

    public Optional<CategoriaProyecto> findById(Integer categoria) {
        return Optional.of(categoriaProyectoRepository.findById(categoria).get());
    }
}
