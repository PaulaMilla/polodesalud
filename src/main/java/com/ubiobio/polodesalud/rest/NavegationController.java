package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.service.NoticiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class NavegationController {
    private final NoticiaService noticiaService;

    @Autowired
    public NavegationController(NoticiaService noticiaService) {  // Constructor con Autowired
        this.noticiaService = noticiaService;
    }

    @GetMapping("/noticia")
    public String mostrarNoticias(Model model) {
        List<NoticiaDTO> noticias = noticiaService.listarTodas();
        model.addAttribute("noticias", noticias);
        return "noticias";  // Asegúrate de que este nombre coincida con "noticia.html"
    }
    @GetMapping("/carreras")
    public String mostrarCarreras() {
        return "carreras";  // Asegúrate de que este nombre coincida con "noticia.html"
    }
    @GetMapping("/proyecto")
    public String mostrarProyectos(Model model) {
        return "proyectos";  // Asegúrate de que este nombre coincida con "noticia.html"
    }
    @GetMapping("/contacto")
    public String mostrarContactos(Model model) {
        return "contactos";  // Asegúrate de que este nombre coincida con "noticia.html"
    }
    @GetMapping("/about-us")
    public String mostrarAboutUs(Model model) {
        return "about-us";  // Asegúrate de que este nombre coincida con "noticia.html"
    }
}
