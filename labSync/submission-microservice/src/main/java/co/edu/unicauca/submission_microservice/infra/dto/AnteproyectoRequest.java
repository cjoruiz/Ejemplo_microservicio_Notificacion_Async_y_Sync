package co.edu.unicauca.submission_microservice.infra.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Datos necesarios para registrar un anteproyecto")
public class AnteproyectoRequest {

    @Schema(example = "Sistema de Gestión de Biblioteca", description = "Título del anteproyecto", requiredMode = io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED)
    private String titulo;

    @Schema(example = "estudiante@unicauca.edu.co", description = "Correo del estudiante")
    private String estudianteEmail;

    @Schema(example = "jefe.departamento@unicauca.edu.co", description = "Correo del jefe de departamento", requiredMode = io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED)
    private String jefeDepartamentoEmail;

    @Schema(example = "tutor1@unicauca.edu.co", description = "Correo del primer tutor")
    private String tutor1Email;

    @Schema(example = "tutor2@unicauca.edu.co", description = "Correo del segundo tutor (opcional)")
    private String tutor2Email;
}