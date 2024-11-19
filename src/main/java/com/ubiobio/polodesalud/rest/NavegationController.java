package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.model.ProfesionalDTO;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class NavegationController {
    private final NoticiaService noticiaService;
    private final ProfesionalService profesionalService;
    private final ProyectoService proyectoService;
    private final CreadorContenidoService creadorContenidoService;
    private final CategoriaNoticiaService categoriaNoticiaService;

    @Autowired
    public NavegationController(NoticiaService noticiaService, ProfesionalService profesionalService, ProyectoService proyectoService, CreadorContenidoService creadorContenidoService, CategoriaNoticiaService categoriaNoticiaService) {  // Constructor con Autowired
        this.noticiaService = noticiaService;
        this.profesionalService = profesionalService;
        this.proyectoService = proyectoService;
        this.creadorContenidoService = creadorContenidoService;
        this.categoriaNoticiaService = categoriaNoticiaService;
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

    @GetMapping("/adminPage")
    public String loginCreador(){
        return ("adminPage");
    }

    @GetMapping("/crearNoticia")
    public String mostrarFormularioCreacion(Model model) {
        model.addAttribute("noticia", new NoticiaDTO());
        model.addAttribute("creadores", creadorContenidoService.getAllCreadores());
        model.addAttribute("categorias", categoriaNoticiaService.obtenerTodas());
        return "crearNoticia";
    }

    @GetMapping("borrarNoticia")
    public String borrarNoticia(Model model) {
        List<NoticiaDTO> noticias = noticiaService.ordenarNoticias();
        model.addAttribute("noticias", noticias);
        return "borrarNoticia";
    }

}
