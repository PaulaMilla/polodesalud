package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.model.ProfesionalDTO;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class NavegationController {
    private final NoticiaService noticiaService;
    private final ProfesionalService profesionalService;
    private final ProyectoService proyectoService;

    @Autowired
    public NavegationController(NoticiaService noticiaService, ProfesionalService profesionalService, ProyectoService proyectoService, CreadorContenidoService creadorContenidoService, CategoriaNoticiaService categoriaNoticiaService) {  // Constructor con Autowired
        this.noticiaService = noticiaService;
        this.profesionalService = profesionalService;
        this.proyectoService = proyectoService;
    }

    @GetMapping("/")
    public String mostrarCarousel(Model model) {
        List<NoticiaDTO> todasLasNoticias = noticiaService.listarTodas();
        List<NoticiaDTO> noticias = todasLasNoticias.stream().limit(3).collect(Collectors.toList());
        List<ProyectoDTO> proyectos = proyectoService.listarTodos();
        model.addAttribute("proyectos", proyectos);
        model.addAttribute("noticias", noticias);
        return "index";
    }

    @GetMapping("/noticia")
    public String mostrarNoticias(Model model) {
        List<NoticiaDTO> noticias = noticiaService.ordenarNoticias();
        model.addAttribute("noticias", noticias);
        return "noticias";  // Asegúrate de que este nombre coincida con "noticia.html"
    }

    @GetMapping("/noticia/buscar")
    public String buscarNoticias(@RequestParam("query") String query, Model model) {
        List<NoticiaDTO> noticias = noticiaService.listarTodas().stream()
                .filter(noticia -> noticia.getTitulo().toLowerCase().contains(query.toLowerCase())
                        || noticia.getDescripcion().toLowerCase().contains(query.toLowerCase())
                        || (noticia.getCategoria() != null
                        && noticia.getCategoria().getNombre().toLowerCase().contains(query.toLowerCase())))
                .collect(Collectors.toList());

        model.addAttribute("noticias", noticias);
        model.addAttribute("query", query);  // para mostrar el valor de búsqueda en la vista
        return "noticias";
    }

    @GetMapping("/noticia/{titulo}")
    public String mostrarDetalleNoticia(@PathVariable String titulo, Model model) {
        // Buscar la noticia por su ID
        Optional<NoticiaDTO> noticia = noticiaService.buscarPorTitulo(titulo);

        // Si no se encuentra la noticia, puedes redirigir a una página de error o manejar la excepción.
        if (noticia.isEmpty()) {
            return "error"; // Página de error personalizada (puedes implementarla).
        }

        model.addAttribute("noticia", noticia.get());
        return "detalle-noticia"; // La vista que muestra los detalles de la noticia.
    }

    @GetMapping("/carrera")
    public String mostrarCarreras() {
        return "carreras";  // Asegúrate de que este nombre coincida con "noticia.html"
    }

    @GetMapping("/proyecto")
    public String mostrarProyectos(Model model) {
        List<ProyectoDTO> proyectos = proyectoService.listarTodos();
        model.addAttribute("proyectos", proyectos);
        return "proyectos";
    }

    @GetMapping("/proyecto/buscar")
    public String buscarProyectos(@RequestParam("query") String query, Model model) {
        List<ProyectoDTO> proyectos = proyectoService.listarTodos().stream()
                .filter(proyecto -> proyecto.getTitulo().toLowerCase().contains(query.toLowerCase())
                        || proyecto.getDescripcion().toLowerCase().contains(query.toLowerCase())
                        || (proyecto.getCategoria() != null
                        && proyecto.getCategoria().getNombre().toLowerCase().contains(query.toLowerCase())))
                .collect(Collectors.toList());

        model.addAttribute("proyectos", proyectos);
        model.addAttribute("query", query);  // para mostrar el valor de búsqueda en la vista
        return "proyectos";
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

    @GetMapping("/login")
    public String iniciarSesion(){
        return "login";
    }

    @GetMapping("/preguntas-frecuentes")
    public String mostrarFAQ() {
        return "preguntas-frecuentes";  // Asegúrate de que este nombre coincida con "noticia.html"
    }



}
