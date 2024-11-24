package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.Proyecto;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.repository.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProyectoService {
    private final ProyectoRepository proyectoRepository;

    @Autowired
    public ProyectoService(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    // Convertir entidad a DTO
    private ProyectoDTO convertirADTO(Proyecto proyecto) {
        return new ProyectoDTO(
                proyecto.getId_proyecto(),
                proyecto.getEstado(),
                proyecto.getFc_proyecto(),
                proyecto.getDescripcion(),
                proyecto.getTitulo(),
                proyecto.getEsborrador(),
                proyecto.getDocumento_adjunto(),
                proyecto.getEnlace(),
                proyecto.getCategoria(),
                proyecto.getCreadorP()
        );
    }

    // Convertir DTO a entidad
    private Proyecto convertirAEntidad(ProyectoDTO proyectoDTO) {
        return new Proyecto(
                proyectoDTO.getEstado(),
                proyectoDTO.getFc_proyecto(),
                proyectoDTO.getDescripcion(),
                proyectoDTO.getTitulo(),
                proyectoDTO.getEsborrador(),
                proyectoDTO.getDocumento_adjunto(),
                proyectoDTO.getEnlace(),
                proyectoDTO.getCategoria(),
                proyectoDTO.getCreadorP()
        );
    }

    public List<ProyectoDTO> listarTodos() {
        List<Proyecto> proyectos = (List<Proyecto>) proyectoRepository.findAll();
        return proyectos.stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    public ProyectoDTO agregarProyecto(ProyectoDTO proyectoDTO) {
        Proyecto proyecto = convertirAEntidad(proyectoDTO);
        Proyecto proyectoGuardado = proyectoRepository.save(proyecto);
        return convertirADTO(proyectoGuardado);
    }


    public Optional<ProyectoDTO> buscarPorId(Integer id) {
        Optional<Proyecto> proyecto = proyectoRepository.findById(id);
        return proyecto.map(this::convertirADTO);
    }

    public void eliminarProyecto(Integer id) {
        proyectoRepository.deleteById(id);
    }
}

