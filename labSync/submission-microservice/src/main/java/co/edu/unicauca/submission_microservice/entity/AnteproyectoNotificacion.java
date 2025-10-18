package co.edu.unicauca.submission_microservice.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO interno para comunicación con el servicio de notificaciones")
public class AnteproyectoNotificacion {

    @Schema(example = "1", description = "ID del anteproyecto como cadena")
    private String idAnteproyecto;

    @Schema(example = "Sistema de Monitoreo Ambiental", description = "Título del anteproyecto")
    private String titulo;

    @Schema(example = "jefe.departamento@unicauca.edu.co", description = "Correo del jefe de departamento")
    private String jefeDepartamentoEmail;

    @Schema(example = "estudiante@unicauca.edu.co", description = "Correo del estudiante")
    private String estudianteEmail;

    @Schema(example = "tutor1@unicauca.edu.co", description = "Correo del primer tutor")
    private String tutor1Email;

    @Schema(example = "tutor2@unicauca.edu.co", description = "Correo del segundo tutor")
    private String tutor2Email;
}