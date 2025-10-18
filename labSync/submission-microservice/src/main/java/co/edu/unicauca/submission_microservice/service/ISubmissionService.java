package co.edu.unicauca.submission_microservice.service;

import co.edu.unicauca.submission_microservice.entity.Anteproyecto;
import co.edu.unicauca.submission_microservice.infra.dto.AnteproyectoRequest;
import jakarta.transaction.Transactional;

public interface ISubmissionService {
    @Transactional
    Anteproyecto obtenerAnteproyecto(Long id);
    
    @Transactional
    Anteproyecto registrarAnteproyecto(AnteproyectoRequest request);
}