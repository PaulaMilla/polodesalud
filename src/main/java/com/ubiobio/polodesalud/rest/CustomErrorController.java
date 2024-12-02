package com.ubiobio.polodesalud.rest;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        // Obtenemos el código de estado HTTP
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        String errorMessage = (String) request.getAttribute("javax.servlet.error.message");

        // Determina el mensaje de error basado en el código de estado
        String errorDescription;
        if (statusCode != null) {
            switch (statusCode) {
                case 403:
                    errorDescription = "Acceso denegado. No tienes permiso para acceder a este recurso.";
                    break;
                case 404:
                    errorDescription = "Página no encontrada. La URL solicitada no existe.";
                    break;
                case 500:
                    errorDescription = "Error interno del servidor. Por favor, inténtalo más tarde.";
                    break;
                default:
                    errorDescription = "Ha ocurrido un error inesperado.";
                    break;
            }
        } else {
            errorDescription = "Error desconocido.";
        }

        // Pasamos los datos a la vista
        model.addAttribute("status", statusCode != null ? statusCode : "Desconocido");
        model.addAttribute("error", errorMessage != null ? errorMessage : "Sin detalles disponibles.");
        model.addAttribute("message", errorDescription);
        model.addAttribute("timestamp", new java.util.Date());

        return "error"; // Nombre de la plantilla Thymeleaf
    }
}