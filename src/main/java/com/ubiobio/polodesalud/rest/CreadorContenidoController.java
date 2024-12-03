package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.model.CategoriaProyecto;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@Controller
@RequestMapping("/admin")
public class CreadorContenidoController {

    private final CreadorContenidoRepository creadorContenidoRepository;
    private final CreadorContenidoService creadorContenidoService;
    private final CategoriaNoticiaService categoriaNoticiaService;
    private final CategoriaProyectoService categoriaProyectoService;
    private final NoticiaService noticiaService;
    private final ProyectoService proyectoService;

    @Autowired
    public CreadorContenidoController(CreadorContenidoRepository CreadorContenidoRepository, CreadorContenidoService creadorContenidoService,CategoriaNoticiaService categoriaNoticiaService, NoticiaService noticiaService, ProyectoService proyectoService, CategoriaProyectoService categoriaProyectoService) {
        this.creadorContenidoRepository = CreadorContenidoRepository;
        this.creadorContenidoService = creadorContenidoService;
        this.categoriaNoticiaService = categoriaNoticiaService;
        this.categoriaProyectoService = categoriaProyectoService;
        this.noticiaService = noticiaService;
        this.proyectoService = proyectoService;
    }

    @GetMapping("/adminPage")
    public String loginCreador(){
        return ("admin/adminPage");
    }


    @GetMapping("/crearNoticia")
    public String mostrarFormularioCreacion(Model model) {
        model.addAttribute("noticia", new NoticiaDTO());
        model.addAttribute("creadores", creadorContenidoService.getAllCreadores());
        model.addAttribute("categorias", categoriaNoticiaService.obtenerTodas());
        return "admin/crearNoticia";
    }

    @PostMapping
    public CreadorContenido agregarCreadorContenido(@RequestBody CreadorContenido creadorContenido) {
        return creadorContenidoRepository.save(creadorContenido);
    }

    @GetMapping("/{id_user}")
    public CreadorContenido buscarCreadorContenidoPorId(@PathVariable Integer id_user) {
        return creadorContenidoRepository.findById(id_user).get();
    }

    @DeleteMapping("/{id_user}")
    public void deletecreadorContenido(@PathVariable Integer id) {
        creadorContenidoRepository.deleteById(id);
    }


    @DeleteMapping("/borrarNoticia/{titulo}")
    public String eliminarNoticiaPorTitulo(@PathVariable String titulo) {
        noticiaService.eliminarPorTitulo(titulo);
        return "redirect:/admin/adminNoticias";
    }

    @GetMapping("/adminNoticias")
    public String listarNoticias(Model model) {
        List<NoticiaDTO> noticias = noticiaService.listarTodas();
        model.addAttribute("noticias", noticias);
        return "admin/adminNoticias";
    }

    @GetMapping("/editarNoticia/{titulo}")
    public String mostrarFormularioEdicion(@PathVariable String titulo, Model model) {
        NoticiaDTO noticia = noticiaService.buscarPorTituloDTO(titulo);
        model.addAttribute("noticia", noticia);
        return "admin/editarNoticia";
    }

    @PutMapping("/actualizarNoticia/{titulo}")
    public String actualizarNoticia(@PathVariable String titulo, @ModelAttribute NoticiaDTO noticiaDTO) {
        noticiaService.actualizarNoticia(titulo, noticiaDTO);
        return "redirect:/admin/adminNoticias";
    }

    @GetMapping("/adminProyectos")
    public String listarProyectos(Model model) {
        List<ProyectoDTO> proyectos = proyectoService.listarTodos();
        model.addAttribute("proyectos", proyectos);
        return "admin/adminProyectos";
    }

    @GetMapping("/crearProyecto")
    public String mostrarFormularioCrearProyecto(Model model) {
        model.addAttribute("creadores", creadorContenidoService.getAllCreadores());
        model.addAttribute("categorias", categoriaProyectoService.obtenerTodas());
        model.addAttribute("proyecto", new ProyectoDTO());
        return "admin/crearProyecto";
    }

    @GetMapping("/editarProyecto/{titulo}")
    public String editarProyecto(@PathVariable("titulo") String titulo, Model model) {
        ProyectoDTO proyecto = proyectoService.buscarPorTituloDTO(titulo); // Asumimos que el servicio obtiene el proyecto por título
        model.addAttribute("proyecto", proyecto);
        return "admin/editarProyecto";
    }

    @PutMapping("/actualizarProyecto/{titulo}")
    public String actualizarProyecto(@PathVariable String titulo, @ModelAttribute ProyectoDTO proyectoDTO) {
        proyectoService.actualizarProyecto(titulo, proyectoDTO);
        return "redirect:/admin/adminProyectos";
    }

    @DeleteMapping("/admin/borrarProyecto/{titulo}")
    public String eliminarProyecto(@PathVariable("titulo") String titulo) {
        proyectoService.eliminarPorTitulo(titulo); // El servicio elimina el proyecto por título
        return "redirect:/admin/adminProyectos";  // Redirige a la página de administración de proyectos
    }

}