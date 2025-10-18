package co.edu.unicauca.submission_microservice.infra.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Respuesta del servicio de notificaciones (usada internamente)")
public class NotificationResponse {

    public NotificationResponse() {}

    @Schema(example = "Notificación enviada correctamente", description = "Mensaje descriptivo")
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