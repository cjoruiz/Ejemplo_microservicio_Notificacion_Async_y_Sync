package co.edu.unicauca.notification_microservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class AnteproyectoNotificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String idAnteproyecto;
    private String titulo;
    private String jefeDepartamentoEmail;
    private String estudianteEmail;
    private String tutor1Email;
    private String tutor2Email;
}