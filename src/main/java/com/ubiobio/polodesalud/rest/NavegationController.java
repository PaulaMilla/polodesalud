package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.model.ProfesionalDTO;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.service.NoticiaService;
import com.ubiobio.polodesalud.service.ProfesionalService;
import com.ubiobio.polodesalud.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class NavegationController {
    private final NoticiaService noticiaService;
    private final ProfesionalService profesionalService;
    private final ProyectoService proyectoService;

    @Autowired
    public NavegationController(NoticiaService noticiaService, ProfesionalService profesionalService, ProyectoService proyectoService) {  // Constructor con Autowired
        this.noticiaService = noticiaService;
        this.profesionalService = profesionalService;
        this.proyectoService = proyectoService;
    }

    @GetMapping("/")
    public String mostrarCarousel(Model model) {
        List<NoticiaDTO> todasLasNoticias = noticiaService.listarTodas();
        List<NoticiaDTO> noticias = todasLasNoticias.stream().limit(3).collect(Collectors.toList());
        model.addAttribute("noticias", noticias);
        return "index";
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
        List<ProyectoDTO> proyectos = proyectoService.listarTodos();

    // Define los estados posibles
        List<String> estados = Arrays.asList("En Planificación", "En Progreso", "Finalizado");

    // Crea un mapa para agrupar los proyectos por estado
        Map<String, List<ProyectoDTO>> proyectosPorEstado = new HashMap<>();
        for(String estado : estados) {
            proyectosPorEstado.put(estado, proyectos.stream()
                    .filter(proyecto -> proyecto.getEstado().equals(estado))
                    .collect(Collectors.toList()));
        }
        model.addAttribute("proyectosPorEstado", proyectosPorEstado);
        model.addAttribute("estados", estados); // Añadir la lista de estados
        return "proyectos";  // Asegúrate de que este nombre coincida con "proyectos.html"
    }

    @GetMapping("/contacto")
    public String mostrarContactos(Model model) {
        List<ProfesionalDTO> profesional = profesionalService.listarTodas();
        model.addAttribute("profesional", profesional);
        return "contactos";  // Asegúrate de que este nombre coincida con "noticia.html"

    }
    @GetMapping("/about-us")
    public String mostrarAboutUs(Model model) {
        return "about-us";  // Asegúrate de que este nombre coincida con "noticia.html"
    }
    @GetMapping ("/profesional")
    public String mostrarProfesionales(Model model){
        return ("profesional"); // Asegúrate de que este nombre coincida con "noticia.html"
    }
    @GetMapping ("/formulariosuscripcion")
    public String mostrarformularios (Model model){
        return ("formulariosuscripcion");
    }
}
