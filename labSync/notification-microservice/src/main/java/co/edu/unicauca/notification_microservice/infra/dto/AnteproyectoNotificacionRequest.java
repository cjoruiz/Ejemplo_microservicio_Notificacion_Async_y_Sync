package co.edu.unicauca.notification_microservice.infra.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Solicitud para enviar notificaciones relacionadas con un anteproyecto")
public class AnteproyectoNotificacionRequest {

    @Schema(example = "ANT-2024-001", description = "Identificador único del anteproyecto")
    private String idAnteproyecto;

    @Schema(example = "Sistema de Gestión de Inventarios", description = "Título del anteproyecto")
    private String titulo;

    @Schema(example = "jefe.departamento@unicauca.edu.co", description = "Correo del jefe de departamento")
    private String jefeDepartamentoEmail;

    @Schema(example = "estudiante@unicauca.edu.co", description = "Correo del estudiante")
    private String estudianteEmail;

    @Schema(example = "tutor1@unicauca.edu.co", description = "Correo del primer tutor")
    private String tutor1Email;

    @Schema(example = "tutor2@unicauca.edu.co", description = "Correo del segundo tutor (opcional)")
    private String tutor2Email;
}