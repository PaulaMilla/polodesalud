package com.ubiobio.polodesalud.rest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.paramnames.ParameterNamesModule;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.service.NoticiaService;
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
public class NoticiaRestControllerTest {
    private JacksonTester<NoticiaDTO> jsonProyecto;
    private MockMvc mockMvc;
    @Mock
    private NoticiaService noticiaService;
    @InjectMocks
    private NoticiaController noticiaController;

    @BeforeEach
    void setup() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule()); // Registra el mÃ³dulo para Java 8
        JacksonTester.initFields(this, objectMapper);

        mockMvc = MockMvcBuilders.standaloneSetup(noticiaController).build();
    }

    @Test
    void siInvocoGetNoticiaConUnIdYExisteUnaNoticiaConEseIdDebeDevolverNoticiaDTOYStatusOk() throws Exception {
        // Given
        NoticiaDTO noticiaDTO = new NoticiaDTO();
        noticiaDTO.setIdPublicacion(1);
        noticiaDTO.setTitulo("Titulo 1");
        noticiaDTO.setContadorVisitas(20);
        noticiaDTO.setFcNoticias(LocalDate.now());
        noticiaDTO.setDescripcion("lalalalala");
        noticiaDTO.setEsBorrador("Si");
        noticiaDTO.setEnlace("www.example.com");
        noticiaDTO.setDocumentoAdjunto("www.document.com");

        given(noticiaService.buscarPorId(1)).willReturn(Optional.of(noticiaDTO));

        // When
        MockHttpServletResponse response = mockMvc.perform(MockMvcRequestBuilders.get("/noticia/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn()
                .getResponse();

        // Then
        assertEquals(HttpStatus.OK.value(),response.getStatus());
        assertEquals(jsonProyecto.write(noticiaDTO).getJson(),response.getContentAsString());
    }



}