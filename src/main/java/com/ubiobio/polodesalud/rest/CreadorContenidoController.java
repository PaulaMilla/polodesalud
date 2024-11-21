package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.service.NoticiaService;
import com.ubiobio.polodesalud.service.CategoriaNoticiaService;
import com.ubiobio.polodesalud.service.CreadorContenidoService;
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
    private final NoticiaService noticiaService;

    @Autowired
    public CreadorContenidoController(CreadorContenidoRepository CreadorContenidoRepository, CreadorContenidoService creadorContenidoService,CategoriaNoticiaService categoriaNoticiaService, NoticiaService noticiaService) {
        this.creadorContenidoRepository = CreadorContenidoRepository;
        this.creadorContenidoService = creadorContenidoService;
        this.categoriaNoticiaService = categoriaNoticiaService;
        this.noticiaService = noticiaService;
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

    @GetMapping("/borrarNoticia")
    public String borrarNoticia(Model model) {
        List<NoticiaDTO> noticias = noticiaService.ordenarNoticias();
        model.addAttribute("noticias", noticias);
        return "/admin/borrarNoticia";
    }

    @DeleteMapping("/borrarNoticia/{titulo}")
    public String eliminarNoticiaPorTitulo(@PathVariable String titulo) {
        noticiaService.eliminarPorTitulo(titulo);
        return "redirect:/admin/adminPage";
    }
}