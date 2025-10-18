package co.edu.unicauca.notification_microservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.unicauca.notification_microservice.entity.AnteproyectoNotificacion;
import co.edu.unicauca.notification_microservice.infra.config.RabbitMQConfig;
import co.edu.unicauca.notification_microservice.repository.AnteproyectoNotificacionRepository;

/**
 * Servicio consumidor de mensajes de RabbitMQ para notificaciones de anteproyectos.
 * Escucha la cola {@code anteproyecto.submitted} y simula el envío de correos electrónicos
 * a los destinatarios: jefe de departamento, estudiante y tutores.
 */
@Service
public class AnteproyectoConsumerService implements IAnteproyectoConsumerService {

    /**
     * Logger para registrar eventos del servicio.
     */
    private static final Logger logger = LoggerFactory.getLogger(AnteproyectoConsumerService.class);

    /**
     * Repositorio para guardar notificaciones en la base de datos local.
     */
    @Autowired
    private AnteproyectoNotificacionRepository repository;

    /**
     * Procesa un mensaje recibido desde RabbitMQ.
     * Guarda la notificación en la base de datos y simula el envío de correos.
     *
     * @param anteproyecto datos del anteproyecto recibidos desde la cola
     */
    @Override
    @RabbitListener(queues = RabbitMQConfig.ANTEPROYECTO_QUEUE)
    public void receiveAnteproyecto(AnteproyectoNotificacion anteproyecto) {
        try {
            // Log inicial para indicar recepción del mensaje
            logger.info("\n===Mensaje recibido desde RabbitMQ\n");

            // Guardar en la base de datos local (opcional)
            repository.save(anteproyecto);

            // Simular envío de correos electrónicos
            enviarNotificaciones(anteproyecto);

            logger.info("Notificaciones enviadas correctamente para anteproyecto ID: {}",
                    anteproyecto.getIdAnteproyecto());

        } catch (Exception e) {
            logger.error("Error procesando mensaje de RabbitMQ: {}", e.getMessage(), e);
        }
    }

    /**
     * Simula el envío de correos electrónicos generando mensajes en el log.
     * Cada destinatario recibe un mensaje personalizado según su rol.
     *
     * @param anteproyecto datos del anteproyecto a notificar
     */
    private void enviarNotificaciones(AnteproyectoNotificacion anteproyecto) {
        StringBuilder mensaje = new StringBuilder();

        // Notificación al Jefe de Departamento
        if (anteproyecto.getJefeDepartamentoEmail() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Nuevo anteproyecto registrado \nbody: El anteproyecto '%s' con ID %s ha sido registrado y está pendiente de revisión.\n",
                    anteproyecto.getJefeDepartamentoEmail(),
                    anteproyecto.getTitulo(),
                    anteproyecto.getIdAnteproyecto()));
        }

        // Notificación al Estudiante
        if (anteproyecto.getEstudianteEmail() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Confirmación de registro de anteproyecto \nbody: Tu anteproyecto '%s' ha sido registrado exitosamente con ID %s.\n",
                    anteproyecto.getEstudianteEmail(),
                    anteproyecto.getTitulo(),
                    anteproyecto.getIdAnteproyecto()));
        }

        // Notificación al Tutor 1
        if (anteproyecto.getTutor1Email() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Asignación como tutor \nbody: Has sido asignado como tutor del anteproyecto '%s' con ID %s.\n",
                    anteproyecto.getTutor1Email(),
                    anteproyecto.getTitulo(),
                    anteproyecto.getIdAnteproyecto()));
        }

        // Notificación al Tutor 2
        if (anteproyecto.getTutor2Email() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Asignación como tutor \nbody: Has sido asignado como tutor del anteproyecto '%s' con ID %s.\n",
                    anteproyecto.getTutor2Email(),
                    anteproyecto.getTitulo(),
                    anteproyecto.getIdAnteproyecto()));
        }

        // Solo logueamos si hay al menos una notificación
        if (mensaje.length() > 0) {
            logger.info(mensaje.toString());
        }
    }
}