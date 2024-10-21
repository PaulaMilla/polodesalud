package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.ProfesionalDTO;
import com.ubiobio.polodesalud.model.Profesional;
import com.ubiobio.polodesalud.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class ProfesionalService {

    private ProfesionalRepository profesionalRepository;

    @Autowired
    public ProfesionalService(ProfesionalRepository profesionalRepository) {this.profesionalRepository = profesionalRepository;}

    private ProfesionalDTO convertirADTO(Profesional profesional) {
        return new ProfesionalDTO(
                profesional.getNombre(),
                profesional.getApellido(),
                profesional.getEstudios(),
                profesional.getCorreo(),
                profesional.getInstitucion_trabajo(),
                profesional.getFoto_perfil(),
                profesional.getNro_telefonico(),
                profesional.getId_profesional(),
                profesional.getCategoriaprof(),
                profesional.getCreadorProf()
        );
    }

    private Profesional convertirAEntidad(ProfesionalDTO profesionalDTO) {
        return new Profesional(
          profesionalDTO.getIdProfesional(),
          profesionalDTO.getNombre(),
          profesionalDTO.getApellido(),
          profesionalDTO.getEstudios(),
          profesionalDTO.getInstitucionTrabajo(),
          profesionalDTO.getFotoPerfil(),
          profesionalDTO.getCorreo(),
          profesionalDTO.getNroTelefonico(),
          profesionalDTO.getCreadorP(),
          profesionalDTO.getCategoriaP()
        );
    }

    // Listar todas los profesionales
    public List<ProfesionalDTO> listarTodas() {
        List<Profesional> profesionales = (List<Profesional>) profesionalRepository.findAll();
        return profesionales.stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    // Agregar un nuevo profesional
    public ProfesionalDTO agregarProfesional(ProfesionalDTO profesionalDTO) {
        Profesional profesional = convertirAEntidad(profesionalDTO);
        Profesional profesionalGuardado = profesionalRepository.save(profesional);
        return convertirADTO(profesionalGuardado);
    }

    // Buscar un profesional por su ID
    public Optional<ProfesionalDTO> buscarPorId(Integer id) {
        Optional<Profesional> profesional = profesionalRepository.findById(id);
        return profesional.map(this::convertirADTO);
    }

    // Eliminar un profesional por su ID
    public void eliminarNoticia(Integer id) {
        profesionalRepository.deleteById(id);
    }

}
