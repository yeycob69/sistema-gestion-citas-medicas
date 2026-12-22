package edu.pe.unamba.citas.controller;

import edu.pe.unamba.citas.model.Especialidad;
import edu.pe.unamba.citas.service.EspecialidadService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
public class EspecialidadController {

    private final EspecialidadService especialidadService;

    public EspecialidadController(EspecialidadService especialidadService) {
        this.especialidadService = especialidadService;
    }

    @GetMapping
    public List<Especialidad> listar() {
        return especialidadService.listar();
    }

    @GetMapping("/{id}")
    public Especialidad obtenerPorId(@PathVariable Long id) {
        return especialidadService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<Especialidad> guardar(@RequestBody Especialidad especialidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(especialidadService.guardar(especialidad));
    }

    @PutMapping("/{id}")
    public Especialidad actualizar(@PathVariable Long id, @RequestBody Especialidad especialidad) {
        return especialidadService.actualizar(id, especialidad);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        especialidadService.eliminar(id);
        return ResponseEntity.ok("Especialidad eliminada correctamente");
    }
}
