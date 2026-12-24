package edu.pe.unamba.citas.repository;

import edu.pe.unamba.citas.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
    List<Medico> findByEspecialidadId(Long especialidadId);
    boolean existsByNombreIgnoreCase(String nombre);
}
