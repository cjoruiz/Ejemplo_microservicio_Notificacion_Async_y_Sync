package co.edu.unicauca.notification_microservice.infra.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Respuesta genérica del servicio de notificaciones")
public class NotificationResponse {

    @Schema(example = "Notificación enviada correctamente", description = "Mensaje descriptivo de la operación")
    private String mensaje;

    @Schema(example = "SUCCESS", allowableValues = {"SUCCESS", "ERROR"}, description = "Estado de la operación")
    private String estado;

    public NotificationResponse(String mensaje) {
        this.mensaje = mensaje;
        this.estado = "SUCCESS";
    }

    public NotificationResponse(String mensaje, String estado) {
        this.mensaje = mensaje;
        this.estado = estado;
    }
}