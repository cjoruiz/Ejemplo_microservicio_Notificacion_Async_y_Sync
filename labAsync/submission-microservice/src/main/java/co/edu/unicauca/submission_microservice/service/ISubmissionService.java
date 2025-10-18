package co.edu.unicauca.submission_microservice.service;

import co.edu.unicauca.submission_microservice.entity.Anteproyecto;
import co.edu.unicauca.submission_microservice.infra.dto.AnteproyectoRequest;
import jakarta.transaction.Transactional;

/**
 * Interfaz del servicio de envío de anteproyectos.
 * Define las operaciones principales para gestionar el ciclo de vida de un anteproyecto:
 * registro, consulta y publicación de eventos en RabbitMQ.
 */
public interface ISubmissionService {

    /**
     * Obtiene un anteproyecto registrado por su identificador único.
     * 
     * @param id identificador del anteproyecto a consultar
     * @return entidad {@link Anteproyecto} si se encuentra
     * @throws RuntimeException si no existe un anteproyecto con el ID proporcionado
     */
    @Transactional
    Anteproyecto obtenerAnteproyecto(Long id);
    
    /**
     * Registra un nuevo anteproyecto en la base de datos y publica un mensaje
     * en la cola de RabbitMQ para notificar a los interesados.
     * 
     * <p>Campos obligatorios: título y correo del jefe de departamento.</p>
     * 
     * @param request datos del anteproyecto a registrar
     * @return entidad {@link Anteproyecto} guardada con su ID asignado
     * @throws IllegalArgumentException si faltan campos obligatorios
     * @throws Exception si ocurre un error durante el registro o la publicación
     */
    @Transactional
    Anteproyecto registrarAnteproyecto(AnteproyectoRequest request) throws Exception;
}