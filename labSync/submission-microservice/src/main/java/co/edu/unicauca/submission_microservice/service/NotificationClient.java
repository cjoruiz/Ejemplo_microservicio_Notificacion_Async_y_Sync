package co.edu.unicauca.submission_microservice.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import co.edu.unicauca.submission_microservice.entity.AnteproyectoNotificacion;
import co.edu.unicauca.submission_microservice.infra.dto.NotificationResponse;

/**
 * Cliente Feign para comunicarse con el microservicio de notificaciones.
 * Permite hacer llamadas HTTP síncronas como si fueran llamadas locales.
 */
@FeignClient(name = "notification-service", url = "http://localhost:8081")
public interface NotificationClient {

    /**
     * Envía una solicitud de notificación al microservicio de notificaciones.
     *
     * @param anteproyecto datos del anteproyecto a notificar
     * @return respuesta del servicio de notificaciones
     */
    @PostMapping("/api/notificaciones/anteproyecto")
    NotificationResponse enviarNotificacion(@RequestBody AnteproyectoNotificacion anteproyecto);
}