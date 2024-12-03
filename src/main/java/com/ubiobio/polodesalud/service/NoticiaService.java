package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.repository.NoticiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NoticiaService {

    private final NoticiaRepository noticiaRepository;

    @Autowired
    public NoticiaService(NoticiaRepository noticiaRepository) {
        this.noticiaRepository = noticiaRepository;
    }

    // Convertir entidad a DTO
    private NoticiaDTO convertirADTO(Noticia noticia) {
        return new NoticiaDTO(
                noticia.getTitulo(),
                noticia.getContadorVisitas(),
                noticia.getFcNoticias(),
                noticia.getDescripcion(),
                noticia.getEsBorrador(),
                noticia.getEnlace(),
                noticia.getDocumentoAdjunto(),
                noticia.getCreadorN(),
                noticia.getCategoria()
        );
    }

    // Convertir DTO a entidad
    private Noticia convertirAEntidad(NoticiaDTO noticiaDTO) {
        return new Noticia(
                noticiaDTO.getTitulo(),
                noticiaDTO.getContadorVisitas(),
                noticiaDTO.getFcNoticias() != null ? noticiaDTO.getFcNoticias() : LocalDate.now(),  // Usamos la fecha actual si no se proporciona una
                noticiaDTO.getDescripcion(),
                noticiaDTO.getEsBorrador(),
                noticiaDTO.getEnlace(),
                noticiaDTO.getDocumentoAdjunto(),
                noticiaDTO.getCategoria(),
                noticiaDTO.getCreadorN()
        );
    }

    // Listar todas las noticias
    public List<NoticiaDTO> listarTodas() {
        List<Noticia> noticias = (List<Noticia>) noticiaRepository.findAll();
        return noticias.stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    // Agregar una nueva noticia
    public NoticiaDTO agregarNoticia(NoticiaDTO noticiaDTO) {
        Noticia noticia = convertirAEntidad(noticiaDTO);
        Noticia noticiaGuardada = noticiaRepository.save(noticia);
        return convertirADTO(noticiaGuardada);
    }

    public Optional<NoticiaDTO> buscarPorId(Integer idPublicacion) {
        Optional<Noticia> noticia = noticiaRepository.findById(idPublicacion);
        return noticia.map(this::convertirADTO);
    }

    public Optional<NoticiaDTO> buscarPorTitulo(String titulo) {
        return noticiaRepository.findAll().stream()
                .filter(noticia -> noticia.getTitulo().equalsIgnoreCase(titulo))
                .map(this::convertirADTO)
                .findFirst();
    }

    // Eliminar una noticia por su ID
    public void eliminarNoticia(Integer id) {
        noticiaRepository.deleteById(id);
    }

    @Transactional
    public void eliminarPorTitulo(String titulo) {
        // Implementación para eliminar la noticia por título
        noticiaRepository.eliminarPorTitulo(titulo);
    }


    public List<NoticiaDTO> ordenarNoticias(){
       return noticiaRepository.listarPorOrden().stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    public NoticiaDTO buscarPorTituloDTO(String titulo) {
        Noticia noticia = noticiaRepository.findByTitulo(titulo)
                .orElseThrow(() -> new RuntimeException("No se encontró una noticia con el título: " + titulo));
        return convertirADTO(noticia);
    }

    public void actualizarNoticia(String titulo, NoticiaDTO noticiaDTO) {
        Noticia noticia = noticiaRepository.findByTitulo(titulo)
                .orElseThrow(() -> new RuntimeException("Noticia no encontrada"));
        noticia.setTitulo(noticiaDTO.getTitulo());
        noticia.setFcNoticias(noticiaDTO.getFcNoticias());
        noticia.setDescripcion(noticiaDTO.getDescripcion());
        noticia.setEsBorrador(noticiaDTO.getEsBorrador());
        noticia.setEnlace(noticiaDTO.getEnlace());
        noticiaRepository.save(noticia);
    }
}
