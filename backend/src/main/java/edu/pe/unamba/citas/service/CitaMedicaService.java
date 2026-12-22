package edu.pe.unamba.citas.service;

import edu.pe.unamba.citas.exception.BadRequestException;
import edu.pe.unamba.citas.exception.ResourceNotFoundException;
import edu.pe.unamba.citas.model.CitaMedica;
import edu.pe.unamba.citas.model.Especialidad;
import edu.pe.unamba.citas.repository.CitaMedicaRepository;
import edu.pe.unamba.citas.repository.EspecialidadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaMedicaService {

    private final CitaMedicaRepository citaRepository;
    private final EspecialidadRepository especialidadRepository;

    public CitaMedicaService(CitaMedicaRepository citaRepository, EspecialidadRepository especialidadRepository) {
        this.citaRepository = citaRepository;
        this.especialidadRepository = especialidadRepository;
    }

    public List<CitaMedica> listar() {
        return citaRepository.findAll();
    }

    public CitaMedica obtenerPorId(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita medica con ID " + id + " no encontrada"));
    }

    public CitaMedica guardar(CitaMedica cita) {
        if (cita.getPaciente() == null || cita.getPaciente().isBlank()) {
            throw new BadRequestException("El nombre del paciente es obligatorio");
        }
        if (cita.getMedico() == null || cita.getMedico().isBlank()) {
            throw new BadRequestException("El nombre del medico es obligatorio");
        }
        if (cita.getFecha() == null || cita.getHora() == null || cita.getHora().isBlank()) {
            throw new BadRequestException("La fecha y la hora de la cita son obligatorias");
        }
        if (cita.getEspecialidad() == null || cita.getEspecialidad().getId() == null) {
            throw new BadRequestException("Debe seleccionar una especialidad medica");
        }

        Especialidad especialidad = especialidadRepository.findById(cita.getEspecialidad().getId())
                .orElseThrow(() -> new ResourceNotFoundException("La especialidad seleccionada no existe"));

        if (citaRepository.existsByMedicoIgnoreCaseAndFechaAndHora(cita.getMedico().trim(), cita.getFecha(), cita.getHora().trim())) {
            throw new BadRequestException("El medico ya tiene una cita reservada en esa fecha y hora");
        }

        cita.setPaciente(cita.getPaciente().trim());
        cita.setMedico(cita.getMedico().trim());
        cita.setHora(cita.getHora().trim());
        cita.setEspecialidad(especialidad);
        if (cita.getEstado() == null || cita.getEstado().isBlank()) {
            cita.setEstado("PROGRAMADA");
        }

        return citaRepository.save(cita);
    }

    public CitaMedica cambiarEstado(Long id, String nuevoEstado) {
        CitaMedica cita = obtenerPorId(id);
        cita.setEstado(nuevoEstado.toUpperCase());
        return citaRepository.save(cita);
    }

    public void eliminar(Long id) {
        CitaMedica existente = obtenerPorId(id);
        citaRepository.delete(existente);
    }
}
