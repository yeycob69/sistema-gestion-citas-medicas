package edu.pe.unamba.citas.controller;

import edu.pe.unamba.citas.exception.BadRequestException;
import edu.pe.unamba.citas.exception.ResourceNotFoundException;
import edu.pe.unamba.citas.model.Especialidad;
import edu.pe.unamba.citas.model.Medico;
import edu.pe.unamba.citas.repository.EspecialidadRepository;
import edu.pe.unamba.citas.repository.MedicoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoRepository medicoRepository;
    private final EspecialidadRepository especialidadRepository;

    public MedicoController(MedicoRepository medicoRepository, EspecialidadRepository especialidadRepository) {
        this.medicoRepository = medicoRepository;
        this.especialidadRepository = especialidadRepository;
    }

    @GetMapping
    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    @GetMapping("/especialidad/{especialidadId}")
    public List<Medico> listarPorEspecialidad(@PathVariable Long especialidadId) {
        return medicoRepository.findByEspecialidadId(especialidadId);
    }

    @PostMapping
    public ResponseEntity<Medico> guardar(@RequestBody Medico medico) {
        if (medico.getNombre() == null || medico.getNombre().isBlank()) {
            throw new BadRequestException("El nombre del medico es obligatorio");
        }
        if (medico.getEspecialidad() == null || medico.getEspecialidad().getId() == null) {
            throw new BadRequestException("Debe indicar una especialidad para el medico");
        }
        Especialidad esp = especialidadRepository.findById(medico.getEspecialidad().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Especialidad no encontrada"));
        medico.setNombre(medico.getNombre().trim());
        medico.setEspecialidad(esp);
        return ResponseEntity.status(HttpStatus.CREATED).body(medicoRepository.save(medico));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        Medico existente = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medico con ID " + id + " no encontrado"));
        medicoRepository.delete(existente);
        return ResponseEntity.ok("Medico eliminado correctamente");
    }
}
