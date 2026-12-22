package edu.pe.unamba.citas.repository;

import edu.pe.unamba.citas.model.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {
    List<CitaMedica> findByFechaOrderByHoraAsc(LocalDate fecha);
    boolean existsByMedicoIgnoreCaseAndFechaAndHora(String medico, LocalDate fecha, String hora);
}
