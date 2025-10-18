package co.edu.unicauca.notification_microservice.service;

import co.edu.unicauca.notification_microservice.infra.dto.AnteproyectoNotificacionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Servicio que simula el envío de notificaciones por correo electrónico.
 * En un entorno real, aquí se integraría con un servicio de correo (SMTP, SendGrid, etc.).
 */
@Service
public class NotificationService implements INotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    @Override
    public void enviarNotificacion(AnteproyectoNotificacionRequest request) {
        StringBuilder mensaje = new StringBuilder();
        mensaje.append("\n===Notificación SÍNCRONA recibida===\n");

        // Notificación al Jefe de Departamento
        if (request.getJefeDepartamentoEmail() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Nuevo anteproyecto registrado \nbody: El anteproyecto '%s' con ID %s ha sido registrado y está pendiente de revisión.\n",
                    request.getJefeDepartamentoEmail(),
                    request.getTitulo(),
                    request.getIdAnteproyecto()));
        }

        // Notificación al Estudiante
        if (request.getEstudianteEmail() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Confirmación de registro de anteproyecto \nbody: Tu anteproyecto '%s' ha sido registrado exitosamente con ID %s.\n",
                    request.getEstudianteEmail(),
                    request.getTitulo(),
                    request.getIdAnteproyecto()));
        }

        // Notificación al Tutor 1
        if (request.getTutor1Email() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Asignación como tutor \nbody: Has sido asignado como tutor del anteproyecto '%s' con ID %s.\n",
                    request.getTutor1Email(),
                    request.getTitulo(),
                    request.getIdAnteproyecto()));
        }

        // Notificación al Tutor 2
        if (request.getTutor2Email() != null) {
            mensaje.append(String.format(
                    "\nde: sistema@fiet.edu.co \npara: %s \nasunto: Asignación como tutor \nbody: Has sido asignado como tutor del anteproyecto '%s' con ID %s.\n",
                    request.getTutor2Email(),
                    request.getTitulo(),
                    request.getIdAnteproyecto()));
        }

        mensaje.append("\n===Notificaciones enviadas correctamente===\n");

        logger.info(mensaje.toString());
    }
}