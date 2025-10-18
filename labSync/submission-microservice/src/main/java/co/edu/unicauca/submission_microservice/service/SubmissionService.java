package co.edu.unicauca.submission_microservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.edu.unicauca.submission_microservice.entity.Anteproyecto;
import co.edu.unicauca.submission_microservice.entity.AnteproyectoNotificacion;
import co.edu.unicauca.submission_microservice.infra.dto.AnteproyectoRequest;
import co.edu.unicauca.submission_microservice.infra.dto.NotificationResponse;
import co.edu.unicauca.submission_microservice.repository.AnteproyectoRepository;

/**
 * Implementación del servicio de envío de anteproyectos en modo síncrono.
 * Coordina el registro en la base de datos y la llamada al servicio de notificaciones.
 */
@Service
public class SubmissionService implements ISubmissionService {

    private static final Logger logger = LoggerFactory.getLogger(SubmissionService.class);

    private final AnteproyectoRepository anteproyectoRepository;
    private final NotificationClient notificationClient;

    public SubmissionService(AnteproyectoRepository anteproyectoRepository,
            NotificationClient notificationClient) {
        this.anteproyectoRepository = anteproyectoRepository;
        this.notificationClient = notificationClient;
    }
    
    @Override
    @Transactional
    public Anteproyecto obtenerAnteproyecto(Long id) {
        logger.info("Buscando anteproyecto con ID: {}", id);
        return anteproyectoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Anteproyecto no encontrado con ID: " + id));
    }
    
    @Override
    @Transactional
    public Anteproyecto registrarAnteproyecto(AnteproyectoRequest request) {
        if (request.getTitulo() == null || request.getJefeDepartamentoEmail() == null) {
            throw new IllegalArgumentException("Título y correo del jefe de departamento son obligatorios");
        }

        logger.info("Registrando nuevo anteproyecto: {}", request.getTitulo());

        Anteproyecto anteproyecto = new Anteproyecto();
        anteproyecto.setTitulo(request.getTitulo());
        anteproyecto.setEstudianteEmail(request.getEstudianteEmail());
        anteproyecto.setJefeDepartamentoEmail(request.getJefeDepartamentoEmail());
        anteproyecto.setTutor1Email(request.getTutor1Email());
        anteproyecto.setTutor2Email(request.getTutor2Email());

        Anteproyecto guardado = anteproyectoRepository.save(anteproyecto);
        logger.info("Anteproyecto guardado en BD con ID: {}", guardado.getId());

        // Preparar notificación para el servicio remoto
        AnteproyectoNotificacion notif = new AnteproyectoNotificacion();
        notif.setIdAnteproyecto(guardado.getId().toString());
        notif.setTitulo(guardado.getTitulo());
        notif.setJefeDepartamentoEmail(guardado.getJefeDepartamentoEmail());
        notif.setEstudianteEmail(guardado.getEstudianteEmail());
        notif.setTutor1Email(guardado.getTutor1Email());
        notif.setTutor2Email(guardado.getTutor2Email());

        // Llamada síncrona al servicio de notificaciones
        try {
            logger.info("Enviando notificación síncrona al servicio de notificaciones para ID: {}", guardado.getId());
            NotificationResponse response = notificationClient.enviarNotificacion(notif);
            logger.info("Notificación procesada. Respuesta: {}", response.getMensaje());
        } catch (Exception e) {
            logger.error("Error al enviar notificación síncrona para ID: {}. Error: {}", guardado.getId(), e.getMessage(), e);
            // Nota: No se lanza la excepción para no revertir el registro del anteproyecto
        }

        return guardado;
    }
}