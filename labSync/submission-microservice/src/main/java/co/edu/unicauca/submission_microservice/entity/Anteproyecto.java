package co.edu.unicauca.submission_microservice.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Schema(description = "Representación de un anteproyecto académico")
public class Anteproyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único generado por la base de datos", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(example = "Plataforma de Aprendizaje en Línea", description = "Título del anteproyecto")
    private String titulo;

    @Schema(example = "estudiante@unicauca.edu.co", description = "Correo del estudiante")
    private String estudianteEmail;

    @Schema(example = "jefe.departamento@unicauca.edu.co", description = "Correo del jefe de departamento")
    private String jefeDepartamentoEmail;

    @Schema(example = "tutor1@unicauca.edu.co", description = "Correo del primer tutor")
    private String tutor1Email;

    @Schema(example = "tutor2@unicauca.edu.co", description = "Correo del segundo tutor")
    private String tutor2Email;
}