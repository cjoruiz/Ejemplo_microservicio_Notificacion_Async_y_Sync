package co.edu.unicauca.notification_microservice.service;

import co.edu.unicauca.notification_microservice.infra.dto.AnteproyectoNotificacionRequest;

/**
 * Interfaz del servicio de notificaciones.
 * Define el contrato para el envío de notificaciones relacionadas con anteproyectos.
 */
public interface INotificationService {
    /**
     * Procesa una solicitud de notificación y simula el envío de correos electrónicos.
     *
     * @param request datos del anteproyecto y destinatarios
     */
    void enviarNotificacion(AnteproyectoNotificacionRequest request);
}