package co.edu.unicauca.submission_microservice.infra.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
/**
 * DTO para recibir los datos de un anteproyecto desde el cliente.
 */
@Data
@Schema(description = "Datos necesarios para registrar un anteproyecto")
public class AnteproyectoRequest {

    @Schema(example = "Plataforma de Aprendizaje en Línea", description = "Título del anteproyecto", requiredMode = Schema.RequiredMode.REQUIRED)
    private String titulo;

    @Schema(example = "estudiante@unicauca.edu.co", description = "Correo del estudiante")
    private String estudianteEmail;

    @Schema(example = "jefe@unicauca.edu.co", description = "Correo del jefe de departamento (obligatorio)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String jefeDepartamentoEmail;

    @Schema(example = "tutor1@unicauca.edu.co", description = "Correo del primer tutor")
    private String tutor1Email;

    @Schema(example = "tutor2@unicauca.edu.co", description = "Correo del segundo tutor (opcional)")
    private String tutor2Email;
}