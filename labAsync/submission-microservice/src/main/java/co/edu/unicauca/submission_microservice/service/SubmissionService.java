package co.edu.unicauca.submission_microservice.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import co.edu.unicauca.submission_microservice.entity.Anteproyecto;
import co.edu.unicauca.submission_microservice.entity.AnteproyectoNotificacion;
import co.edu.unicauca.submission_microservice.infra.config.RabbitMQConfig;
import co.edu.unicauca.submission_microservice.infra.dto.AnteproyectoRequest;
import co.edu.unicauca.submission_microservice.repository.AnteproyectoRepository;
import jakarta.transaction.Transactional;

/**
 * Implementación del servicio de envío de anteproyectos.
 * Gestiona el registro en la base de datos y la publicación en RabbitMQ.
 */
@Service
public class SubmissionService implements ISubmissionService {

    private final AnteproyectoRepository anteproyectoRepository;
    private final RabbitTemplate rabbitTemplate;

    public SubmissionService(AnteproyectoRepository anteproyectoRepository,
                             RabbitTemplate rabbitTemplate) {
        this.anteproyectoRepository = anteproyectoRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    @Transactional
    public Anteproyecto obtenerAnteproyecto(Long id) {
        return anteproyectoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Anteproyecto no encontrado con ID: " + id));
    }

    @Override
    @Transactional
    public Anteproyecto registrarAnteproyecto(AnteproyectoRequest request) throws Exception {
        if (request.getTitulo() == null || request.getJefeDepartamentoEmail() == null) {
            throw new IllegalArgumentException("Título y correo del jefe son obligatorios");
        }

        Anteproyecto anteproyecto = new Anteproyecto();
        anteproyecto.setTitulo(request.getTitulo());
        anteproyecto.setEstudianteEmail(request.getEstudianteEmail());
        anteproyecto.setJefeDepartamentoEmail(request.getJefeDepartamentoEmail());
        anteproyecto.setTutor1Email(request.getTutor1Email());
        anteproyecto.setTutor2Email(request.getTutor2Email());

        Anteproyecto guardado = anteproyectoRepository.save(anteproyecto);

        // Preparar mensaje para RabbitMQ
        AnteproyectoNotificacion notificacion = new AnteproyectoNotificacion();
        notificacion.setIdAnteproyecto(guardado.getId().toString());
        notificacion.setTitulo(guardado.getTitulo());
        notificacion.setJefeDepartamentoEmail(guardado.getJefeDepartamentoEmail());
        notificacion.setEstudianteEmail(guardado.getEstudianteEmail());
        notificacion.setTutor1Email(guardado.getTutor1Email());
        notificacion.setTutor2Email(guardado.getTutor2Email());

        // Publicar en la cola
        rabbitTemplate.convertAndSend(RabbitMQConfig.ANTEPROYECTO_QUEUE, notificacion);

        return guardado;
    }
}