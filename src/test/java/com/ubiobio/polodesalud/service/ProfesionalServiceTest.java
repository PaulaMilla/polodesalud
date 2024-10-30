package com.ubiobio.polodesalud.service;
import com.ubiobio.polodesalud.model.Profesional;
import com.ubiobio.polodesalud.model.ProfesionalDTO;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import com.ubiobio.polodesalud.repository.CategoriaContactoRepository;
import com.ubiobio.polodesalud.repository.ProfesionalRepository;
import com.ubiobio.polodesalud.service.ProfesionalService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class ProfesionalServiceTest {
    @Mock
    private ProfesionalRepository profesionalRepository;
    @Mock
    private CategoriaContactoRepository categoriaContactoRepository;
    @Mock
    private CreadorContenidoRepository creadorContenidoRepository;
    @InjectMocks
    private ProfesionalService profesionalService;





        @Test
        void siInvocoListarTodasYExistenProfesionalesDebeRetornarEmpleadoDTOList() {
            // Arrange
            List<ProfesionalDTO> resultado;
            List<Profesional> profesional = getListaProfesional();
            //mock -> impostor...
            when(profesionalRepository.findAll()).thenReturn(profesional); // esto es de mockito

            // Act
            resultado = profesionalService.listarTodas();

            // Assert
            assertNotNull(resultado);
            assertEquals(profesional.size(), resultado.size());
            assertEquals(profesional.get(0).getId_profesional(), resultado.get(0).getIdProfesional());
            assertEquals(profesional.get(1).getId_profesional(), resultado.get(1).getIdProfesional());
        }


    private List<Profesional> getListaProfesional() {
        Profesional profesional1 = new Profesional();
        profesional1.setNombre("Juanito");
        profesional1.setApellido("Perez");
        profesional1.setEstudios("Ingeniero Comercial");
        profesional1.setInstitucion_trabajo("Banco Chile");
        profesional1.setFoto_perfil("www.drive.com/fotoperfil1");
        profesional1.setCorreo("juanitoperez99@gmail.com");
        profesional1.setNro_telefonico(11223310);

        Profesional profesional2 = new Profesional();
        profesional2.setNombre("Martin");
        profesional2.setApellido("Contreras");
        profesional2.setEstudios("Medico Cirujano");
        profesional2.setInstitucion_trabajo("Clinica Chillan");
        profesional2.setFoto_perfil("www.drive.com/fotoperfil2");
        profesional2.setCorreo("docmartincontreras99@gmail.com");
        profesional2.setNro_telefonico(44556610);


        Profesional profesional3 = new Profesional();
        profesional3.setNombre("Jorge");
        profesional3.setApellido("Bustamante");
        profesional3.setEstudios("Trabajador Social");
        profesional3.setInstitucion_trabajo("Municipalidad de Chillan");
        profesional3.setFoto_perfil("www.drive.com/fotoperfil3");
        profesional3.setCorreo("jorgebustamante5000@gmail.com");
        profesional3.setNro_telefonico(77889910);

        List<Profesional> profesionales = new ArrayList<>();
        profesionales.add(profesional1);
        profesionales.add(profesional2);
        profesionales.add(profesional3);

        return profesionales;
    }


}