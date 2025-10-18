package co.edu.unicauca.submission_microservice.controller;

import co.edu.unicauca.submission_microservice.entity.Anteproyecto;
import co.edu.unicauca.submission_microservice.infra.dto.AnteproyectoRequest;
import co.edu.unicauca.submission_microservice.service.ISubmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submission")
@Tag(name = "Anteproyectos", description = "Gestión de anteproyectos académicos: registro y consulta")
public class SubmissionController {

    @Autowired
    private ISubmissionService submissionService;

    @PostMapping("/anteproyecto")
    @Operation(
        summary = "Registrar un nuevo anteproyecto",
        description = "Registra un anteproyecto en la base de datos y envía notificaciones síncronas a los involucrados."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Anteproyecto registrado exitosamente",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = Anteproyecto.class)
        )
    )
    @ApiResponse(
        responseCode = "400",
        description = "Solicitud inválida (faltan campos obligatorios)",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(example = "{\"error\": \"Título y correo del jefe de departamento son obligatorios\"}")
        )
    )
    @ApiResponse(
        responseCode = "500",
        description = "Error interno del servidor",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(example = "{\"error\": \"Error interno\"}")
        )
    )
    public ResponseEntity<?> registrarAnteproyecto(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Datos del anteproyecto a registrar",
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AnteproyectoRequest.class)
            )
        )
        @RequestBody AnteproyectoRequest request) {

        try {
            Anteproyecto resultado = submissionService.registrarAnteproyecto(request);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("{\"error\": \"Error interno\"}");
        }
    }

    @GetMapping("/anteproyecto/{id}")
    @Operation(
        summary = "Obtener un anteproyecto por ID",
        description = "Recupera los detalles de un anteproyecto registrado usando su identificador único."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Anteproyecto encontrado",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = Anteproyecto.class)
        )
    )
    @ApiResponse(
        responseCode = "404",
        description = "Anteproyecto no encontrado",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(example = "{\"error\": \"Anteproyecto no encontrado con ID: 123\"}")
        )
    )
    public ResponseEntity<?> obtenerAnteproyecto(
        @io.swagger.v3.oas.annotations.Parameter(
            name = "id",
            description = "ID del anteproyecto a buscar",
            example = "1",
            required = true
        )
        @PathVariable Long id) {

        try {
            Anteproyecto anteproyecto = submissionService.obtenerAnteproyecto(id);
            return ResponseEntity.ok(anteproyecto);
        } catch (Exception e) {
            return ResponseEntity.status(404).body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}