package co.edu.unicauca.submission_microservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.edu.unicauca.submission_microservice.entity.Anteproyecto;
import co.edu.unicauca.submission_microservice.infra.dto.AnteproyectoRequest;
import co.edu.unicauca.submission_microservice.service.ISubmissionService;

/**
 * Controlador REST para gestionar el registro y consulta de anteproyectos.
 * Al registrar un anteproyecto, se publica un mensaje en RabbitMQ para notificar a los interesados.
 */
@RestController
@RequestMapping("/api/submission")
@Tag(name = "Envío de Anteproyectos", description = "Gestión del registro y consulta de anteproyectos")
public class SubmissionController {

    @Autowired
    private ISubmissionService submissionService;

    @Operation(
        summary = "Registrar un nuevo anteproyecto",
        description = "Registra un anteproyecto en la base de datos y publica un mensaje en RabbitMQ " +
                      "para que el microservicio de notificaciones envíe correos a los destinatarios.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Datos del anteproyecto a registrar",
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AnteproyectoRequest.class),
                examples = @ExampleObject(
                    name = "Ejemplo de anteproyecto",
                    value = """
                    {
                      "titulo": "Sistema de Gestión de Biblioteca",
                      "estudianteEmail": "estudiante@unicauca.edu.co",
                      "jefeDepartamentoEmail": "jefe@unicauca.edu.co",
                      "tutor1Email": "tutor1@unicauca.edu.co",
                      "tutor2Email": "tutor2@unicauca.edu.co"
                    }
                    """
                )
            )
        ),
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Anteproyecto registrado exitosamente",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Anteproyecto.class),
                    examples = @ExampleObject(
                        name = "Respuesta exitosa",
                        value = """
                        {
                          "id": 1,
                          "titulo": "Sistema de Gestión de Biblioteca",
                          "estudianteEmail": "estudiante@unicauca.edu.co",
                          "jefeDepartamentoEmail": "jefe@unicauca.edu.co",
                          "tutor1Email": "tutor1@unicauca.edu.co",
                          "tutor2Email": "tutor2@unicauca.edu.co"
                        }
                        """
                    )
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Solicitud inválida (faltan campos obligatorios)",
                content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                        name = "Error de validación",
                        value = """
                        {"error": "Título y correo del jefe son obligatorios"}
                        """
                    )
                )
            ),
            @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                        name = "Error interno",
                        value = """
                        {"error": "Error interno"}
                        """
                    )
                )
            )
        }
    )
    @PostMapping("/anteproyecto")
    public ResponseEntity<?> registrarAnteproyecto(@RequestBody AnteproyectoRequest request) {
        try {
            Anteproyecto resultado = submissionService.registrarAnteproyecto(request);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("{\"error\": \"Error interno\"}");
        }
    }

    @Operation(
        summary = "Obtener un anteproyecto por ID",
        description = "Recupera los datos de un anteproyecto registrado usando su identificador único.",
        parameters = {
            @io.swagger.v3.oas.annotations.Parameter(
                name = "id",
                description = "ID del anteproyecto a consultar",
                required = true,
                example = "1"
            )
        },
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Anteproyecto encontrado",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Anteproyecto.class),
                    examples = @ExampleObject(
                        name = "Anteproyecto encontrado",
                        value = """
                        {
                          "id": 1,
                          "titulo": "Sistema de Gestión de Biblioteca",
                          "estudianteEmail": "estudiante@unicauca.edu.co",
                          "jefeDepartamentoEmail": "jefe@unicauca.edu.co",
                          "tutor1Email": "tutor1@unicauca.edu.co",
                          "tutor2Email": "tutor2@unicauca.edu.co"
                        }
                        """
                    )
                )
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Anteproyecto no encontrado",
                content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                        name = "No encontrado",
                        value = """
                        {"error": "Anteproyecto no encontrado con ID: 999"}
                        """
                    )
                )
            )
        }
    )
    @GetMapping("/anteproyecto/{id}")
    public ResponseEntity<?> obtenerAnteproyecto(@PathVariable Long id) {
        try {
            Anteproyecto anteproyecto = submissionService.obtenerAnteproyecto(id);
            return ResponseEntity.ok(anteproyecto);
        } catch (Exception e) {
            return ResponseEntity.status(404).body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}