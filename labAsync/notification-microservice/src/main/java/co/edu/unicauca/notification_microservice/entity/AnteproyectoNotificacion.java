package co.edu.unicauca.notification_microservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Representa un mensaje de notificación de anteproyecto recibido desde RabbitMQ.
 * Se utiliza para almacenar temporalmente el evento en la base de datos local
 * y para procesar el envío de correos electrónicos.
 */
@Entity
@Data
@NoArgsConstructor
public class AnteproyectoNotificacion implements Serializable {

    /**
     * Identificador único generado por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Identificador único del anteproyecto (por ejemplo: AP-2024-001).
     */
    private String idAnteproyecto;

    /**
     * Título del anteproyecto.
     */
    private String titulo;

    /**
     * Correo electrónico del jefe de departamento.
     */
    private String jefeDepartamentoEmail;

    /**
     * Correo electrónico del estudiante.
     */
    private String estudianteEmail;

    /**
     * Correo electrónico del primer tutor.
     */
    private String tutor1Email;

    /**
     * Correo electrónico del segundo tutor (opcional).
     */
    private String tutor2Email;
}