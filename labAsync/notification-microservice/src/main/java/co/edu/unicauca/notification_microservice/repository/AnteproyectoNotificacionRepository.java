package co.edu.unicauca.notification_microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.unicauca.notification_microservice.entity.AnteproyectoNotificacion;

/**
 * Repositorio JPA para gestionar la persistencia de notificaciones de anteproyectos.
 * Proporciona operaciones CRUD básicas sobre la entidad {@link AnteproyectoNotificacion}.
 */
@Repository
public interface AnteproyectoNotificacionRepository extends JpaRepository<AnteproyectoNotificacion, Long> {
    // Métodos adicionales pueden agregarse aquí si se necesitan consultas personalizadas.
}