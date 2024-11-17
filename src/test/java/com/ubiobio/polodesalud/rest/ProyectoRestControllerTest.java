package com.ubiobio.polodesalud.rest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.paramnames.ParameterNamesModule;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.service.ProyectoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
public class ProyectoRestControllerTest {
    private JacksonTester<ProyectoDTO> jsonProyecto;
    private MockMvc mockMvc;
    @Mock
    private ProyectoService proyectoService;
    @InjectMocks
    private ProyectoController proyectoController;

    @BeforeEach
    void setup() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule()); // Registra el módulo para Java 8
        JacksonTester.initFields(this, objectMapper);

        mockMvc = MockMvcBuilders.standaloneSetup(proyectoController).build();
    }

    @Test
    void siInvocoGetProyectoConUnIdYExisteUnProyectoConEseIdDebeDevolverProyectoDTOYStatusOk() throws Exception {
        // Given
        ProyectoDTO proyectoDTO = new ProyectoDTO();
        proyectoDTO.setId_proyecto(1);
        proyectoDTO.setEstado("Finalizado");
        proyectoDTO.setFc_proyecto(LocalDate.now());
        proyectoDTO.setDescripcion("lalalalala");
        proyectoDTO.setTitulo("titulo");
        proyectoDTO.setEsborrador("No");
        proyectoDTO.setDocumento_adjunto("documento adjunto");

        given(proyectoService.buscarPorId(1)).willReturn(Optional.of(proyectoDTO));

        // When
        MockHttpServletResponse response = mockMvc.perform(MockMvcRequestBuilders.get("/proyecto/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn()
                .getResponse();

        // Then
        assertEquals(HttpStatus.OK.value(),response.getStatus());
        assertEquals(jsonProyecto.write(proyectoDTO).getJson(),response.getContentAsString());
    }



}
