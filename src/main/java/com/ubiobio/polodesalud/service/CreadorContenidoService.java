package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import com.ubiobio.polodesalud.repository.NoticiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreadorContenidoService {

    @Autowired
    private CreadorContenidoRepository creadorContenidoRepository;

    // Método para guardar un nuevo CreadorContenido
    public CreadorContenido saveCreador(CreadorContenido creadorContenido) {
        return creadorContenidoRepository.save(creadorContenido);
    }

    // Método para obtener todos los Creadores de Contenido
    public List<CreadorContenido> getAllCreadores() {
        return creadorContenidoRepository.findAll();
    }

    // Método para obtener un CreadorContenido por su id
    public Optional<CreadorContenido> getCreadorById(Integer id) {
        return creadorContenidoRepository.findById(id);
    }

    // Método para actualizar un CreadorContenido
    public CreadorContenido updateCreador(CreadorContenido creadorContenido) {
        if(creadorContenidoRepository.existsById(creadorContenido.getId_user())) {
            return creadorContenidoRepository.save(creadorContenido);
        } else {
            throw new IllegalArgumentException("El creador de contenido con ID " + creadorContenido.getId_user() + " no existe.");
        }
    }

    // Método para eliminar un CreadorContenido por su id
    public void deleteCreador(Integer id) {
        if(creadorContenidoRepository.existsById(id)) {
            creadorContenidoRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("El creador de contenido con ID " + id + " no existe.");
        }
    }

    public CreadorContenido findById(Integer creadorN) {
        return creadorContenidoRepository.findById(creadorN).get();
    }
}
