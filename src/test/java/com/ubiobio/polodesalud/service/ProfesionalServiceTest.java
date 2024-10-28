package com.ubiobio.polodesalud.service;
import com.ubiobio.polodesalud.repository.ProfesionalRepository;
import com.ubiobio.polodesalud.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


    @ExtendWith(MockitoExtension.class)
    public class ProfesionalServiceTest {
        @Mock
        private ProfesionalRepository profesionalRepository;
        @InjectMocks
        private ProfesionalService profesionalService;



        @Test
        void siInvocoListarTodasYExistenProfesionalesDebeRetornarEmpleadoDTOList() {
            // Arrange
            List<ProfesionalDTO> resultado;
            List<Profesional> profesional = getListaEm();
            //mock -> impostor...
            when(profesionalRepository.findAll()).thenReturn(profesional); // esto es de mockito

            // Act
            resultado = profesionalService.findEmpleados();

            // Assert
            assertNotNull(resultado);
            assertEquals(profesional.size(),resultado.size());
            assertEquals(profesional.get(0).getIdProfesional(),resultado.get(0).getIdProfesional());
            assertEquals(profesional.get(1).getIdProfesional(),resultado.get(1).getIdProfesional());
        }

    }


