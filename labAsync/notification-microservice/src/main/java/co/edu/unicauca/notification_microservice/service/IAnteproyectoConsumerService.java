package co.edu.unicauca.notification_microservice.service;

import co.edu.unicauca.notification_microservice.entity.AnteproyectoNotificacion;

/**
 * Interfaz que define el contrato para el procesamiento de mensajes
 * de notificación de anteproyectos recibidos desde RabbitMQ.
 * 
 * <p>Esta interfaz es implementada por {@link AnteproyectoConsumerService},
 * el cual escucha la cola de mensajes y ejecuta la lógica de notificación.</p>
 */
public interface IAnteproyectoConsumerService {

    /**
     * Procesa un mensaje de anteproyecto recibido desde la cola de RabbitMQ.
     * 
     * <p>Este método es invocado automáticamente por el listener de RabbitMQ
     * cuando un nuevo mensaje llega a la cola {@code anteproyecto.submitted}.</p>
     * 
     * <p>La implementación típica incluye:
     * <ul>
     *   <li>Almacenamiento del mensaje en la base de datos local (opcional)</li>
     *   <li>Simulación del envío de correos electrónicos a los destinatarios</li>
     *   <li>Registro de eventos en los logs</li>
     * </ul>
     * </p>
     * 
     * @param anteproyecto objeto que contiene los datos del anteproyecto
     *                      recibido desde la cola de mensajes.
     *                      No debe ser nulo.
     */
    void receiveAnteproyecto(AnteproyectoNotificacion anteproyecto);
}