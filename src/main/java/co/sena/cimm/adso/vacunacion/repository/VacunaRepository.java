package co.sena.cimm.adso.vacunacion.repository;

import co.sena.cimm.adso.vacunacion.model.Vacuna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para Vacuna.
 */
@Repository
public interface VacunaRepository extends JpaRepository<Vacuna, Long> {

    // Busca por lote y nombre (unique constraint)
    Optional<Vacuna> findByLoteAndNombre(String lote, String nombre);

    // Vacunas cuya fecha_vencimiento es posterior a hoy (no vencidas)
    List<Vacuna> findByFechaVencimientoAfter(LocalDate fecha);

    // Vacunas por laboratorio
    List<Vacuna> findByLaboratorio(String laboratorio);
}