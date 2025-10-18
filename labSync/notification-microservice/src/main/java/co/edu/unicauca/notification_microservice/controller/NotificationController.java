package co.edu.unicauca.notification_microservice.controller;

import co.edu.unicauca.notification_microservice.infra.dto.AnteproyectoNotificacionRequest;
import co.edu.unicauca.notification_microservice.infra.dto.NotificationResponse;
import co.edu.unicauca.notification_microservice.service.INotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para el servicio de notificaciones.
 * Expone un endpoint para recibir solicitudes síncronas de notificación
 * desde el microservicio de envío (submission-microservice).
 */
@RestController
@RequestMapping("/api/notificaciones")
@Tag(name = "Notificaciones", description = "Endpoints para el envío de notificaciones relacionadas con anteproyectos")
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    @Autowired
    private INotificationService notificationService;

    @PostMapping("/anteproyecto")
    @Operation(
        summary = "Enviar notificaciones para un anteproyecto",
        description = "Envía notificaciones por correo (simuladas) al jefe de departamento, estudiante y tutores cuando se registra un nuevo anteproyecto."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Notificación enviada correctamente",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = NotificationResponse.class)
        )
    )
    @ApiResponse(
        responseCode = "500",
        description = "Error interno del servidor al procesar la notificación",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = NotificationResponse.class)
        )
    )
    public ResponseEntity<NotificationResponse> notificarAnteproyecto(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Datos del anteproyecto y correos de los destinatarios",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AnteproyectoNotificacionRequest.class)
                )
            )
            @RequestBody AnteproyectoNotificacionRequest request) {

        try {
            notificationService.enviarNotificacion(request);
            return ResponseEntity.ok(new NotificationResponse("Notificación enviada correctamente"));
        } catch (Exception e) {
            log.error("Error al procesar notificación para el ante-proyecto: {}", request.getTitulo(), e);
            return ResponseEntity
                    .status(500)
                    .body(new NotificationResponse("Error interno al enviar notificación", "ERROR"));
        }
    }
}