package co.edu.unicauca.submission_microservice.entity;

import java.io.Serializable;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO interno para el mensaje que se publica en RabbitMQ.
 * Debe tener la misma estructura que la entidad del notification-microservice.
 */
@Data
@NoArgsConstructor
public class AnteproyectoNotificacion implements Serializable {
    
    private String idAnteproyecto;
    private String titulo;
    private String jefeDepartamentoEmail;
    private String estudianteEmail;
    private String tutor1Email;
    private String tutor2Email;
}