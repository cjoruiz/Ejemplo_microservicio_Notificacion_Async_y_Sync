package co.edu.unicauca.submission_microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.unicauca.submission_microservice.entity.Anteproyecto;

@Repository
public interface AnteproyectoRepository extends JpaRepository<Anteproyecto, Long> {
}
