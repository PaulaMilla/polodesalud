package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.service.NoticiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/noticias")
public class NoticiaController {

    private final NoticiaService noticiaService;

    @Autowired
    public NoticiaController(NoticiaService noticiaService) {
        this.noticiaService = noticiaService;
    }

    // Listar todas las noticias
    @GetMapping
    public List<NoticiaDTO> listar() {
        return noticiaService.listarTodas();
    }

    // Agregar una nueva noticia
    @PostMapping
    public NoticiaDTO agregarNoticia(@RequestBody NoticiaDTO noticiaDTO) {
        return noticiaService.agregarNoticia(noticiaDTO);
    }

    // Buscar una noticia por su ID
    @GetMapping("/{id}")
    public NoticiaDTO buscarNoticiaPorId(@PathVariable Integer id) {
        Optional<NoticiaDTO> noticiaDTO = noticiaService.buscarPorId(id);
        return noticiaDTO.orElse(null);
    }

    // Eliminar una noticia por su ID
    @DeleteMapping("/{id}")
    public void eliminarNoticia(@PathVariable Integer id) {
        noticiaService.eliminarNoticia(id);
    }
}
