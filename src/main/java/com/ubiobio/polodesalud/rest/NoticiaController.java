package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.CategoriaNoticia;
import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.service.CategoriaNoticiaService;
import com.ubiobio.polodesalud.service.CreadorContenidoService;
import com.ubiobio.polodesalud.service.NoticiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/noticia")
public class NoticiaController {

    private final NoticiaService noticiaService;
    private final CreadorContenidoService creadorContenidoService;
    private final CategoriaNoticiaService categoriaNoticiaService;

    @Autowired
    public NoticiaController(NoticiaService noticiaService, CreadorContenidoService creadorContenidoService, CategoriaNoticiaService categoriaNoticiaService) {
        this.noticiaService = noticiaService;
        this.creadorContenidoService = creadorContenidoService;
        this.categoriaNoticiaService = categoriaNoticiaService;
    }

    // Agregar una nueva noticia
    @PostMapping
    public NoticiaDTO agregarNoticia(@RequestBody NoticiaDTO noticiaDTO) {
        return noticiaService.agregarNoticia(noticiaDTO);
    }

    // Buscar una noticia por su ID
    @ResponseBody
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

    @PostMapping("/crearNoticia")
    public String guardarNoticia(@ModelAttribute("noticia") NoticiaDTO noticiaDTO) {
        noticiaService.agregarNoticia(noticiaDTO);
        return "redirect:/adminPage"; // Redirigir a la misma página o a una lista de noticias
    }

    @DeleteMapping("/borrarNoticia")
    public String eliminarNoticiaPorTitulo(@PathVariable String titulo) {
        noticiaService.eliminarPorTitulo(titulo);
        return "adminPage";
    }
}
