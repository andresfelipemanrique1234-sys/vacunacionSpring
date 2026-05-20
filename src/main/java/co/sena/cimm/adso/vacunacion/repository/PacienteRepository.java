package co.sena.cimm.adso.vacunacion.repository;

import co.sena.cimm.adso.vacunacion.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para Paciente.
 * Reemplaza al PacienteDAO.java de 80+ lineas del proyecto de Servlets.
 * Spring genera la implementacion automaticamente.
 */
@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Spring genera el SQL automaticamente a partir del nombre del metodo:
    // findByDocumento -> SELECT * FROM pacientes WHERE documento = ?
    Optional<Paciente> findByDocumento(String documento);
}