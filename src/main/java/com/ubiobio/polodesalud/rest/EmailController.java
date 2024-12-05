package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.ClienteSuscritoDTO;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;
import com.ubiobio.polodesalud.service.ClienteSuscritoService;
import com.ubiobio.polodesalud.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmailController {
    private final EmailService emailService;
    private final ClienteSuscritoService clienteSuscritoService;

    public EmailController(EmailService emailService, ClienteSuscritoService clienteSuscritoService) {
        this.emailService = emailService;
        this.clienteSuscritoService = clienteSuscritoService;
    }


    @PostMapping("/suscribir")
    public String suscribirCliente(ClienteSuscritoDTO clienteDTO, Model model) {

        try {
            int id_cliente = clienteSuscritoService.agregarClienteSuscrito(clienteDTO);
            // Enviar correo de confirmación
            String subject = "Suscripción exitosa";
            String text = String.format(
                    "Hola %s,\n\nGracias por suscribirte. Recibirás notificaciones de nuestras noticias y proyectos.\n\n" +
                            "Si deseas desuscribirte, haz clic en el siguiente enlace:\n" +
                            "http://localhost:8080/desuscribir/%d\n\nSaludos,\nEl equipo.",
                    clienteDTO.getNombre(), id_cliente
            );
            emailService.sendEmail(clienteDTO.getCorreo(), subject, text);
            model.addAttribute("mensaje", "Suscripción exitosa. Revisa tu correo.");

        } catch (Exception e) {
            model.addAttribute("mensaje", e.getMessage());
        }
        return "resultadoSuscripcion";
    }

    @GetMapping("/desuscribir/{id}")
    public String desuscribir(@PathVariable Integer id, Model model) {
        clienteSuscritoService.eliminarClienteSuscrito(id);
        model.addAttribute("mensaje", "Te has desuscrito exitosamente.");
        return "resultadoSuscripcion";
    }

}