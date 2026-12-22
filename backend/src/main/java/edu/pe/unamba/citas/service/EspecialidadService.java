package edu.pe.unamba.citas.service;

import edu.pe.unamba.citas.exception.BadRequestException;
import edu.pe.unamba.citas.exception.ResourceNotFoundException;
import edu.pe.unamba.citas.model.Especialidad;
import edu.pe.unamba.citas.repository.EspecialidadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadService {

    private final EspecialidadRepository especialidadRepository;

    public EspecialidadService(EspecialidadRepository especialidadRepository) {
        this.especialidadRepository = especialidadRepository;
    }

    public List<Especialidad> listar() {
        return especialidadRepository.findAll();
    }

    public Especialidad obtenerPorId(Long id) {
        return especialidadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad con ID " + id + " no encontrada"));
    }

    public Especialidad guardar(Especialidad especialidad) {
        if (especialidad.getNombre() == null || especialidad.getNombre().isBlank()) {
            throw new BadRequestException("El nombre de la especialidad es obligatorio");
        }
        if (especialidadRepository.existsByNombreIgnoreCase(especialidad.getNombre().trim())) {
            throw new BadRequestException("La especialidad '" + especialidad.getNombre() + "' ya existe");
        }
        especialidad.setNombre(especialidad.getNombre().trim());
        return especialidadRepository.save(especialidad);
    }

    public Especialidad actualizar(Long id, Especialidad datos) {
        Especialidad existente = obtenerPorId(id);
        if (datos.getNombre() != null && !datos.getNombre().isBlank()) {
            existente.setNombre(datos.getNombre().trim());
        }
        if (datos.getDescripcion() != null) {
            existente.setDescripcion(datos.getDescripcion().trim());
        }
        return especialidadRepository.save(existente);
    }

    public void eliminar(Long id) {
        Especialidad existente = obtenerPorId(id);
        especialidadRepository.delete(existente);
    }
}
