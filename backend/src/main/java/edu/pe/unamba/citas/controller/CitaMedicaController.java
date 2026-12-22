package edu.pe.unamba.citas.controller;

import edu.pe.unamba.citas.model.CitaMedica;
import edu.pe.unamba.citas.service.CitaMedicaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/citas")
public class CitaMedicaController {

    private final CitaMedicaService citaService;

    public CitaMedicaController(CitaMedicaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping
    public List<CitaMedica> listar() {
        return citaService.listar();
    }

    @GetMapping("/{id}")
    public CitaMedica obtenerPorId(@PathVariable Long id) {
        return citaService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<CitaMedica> guardar(@RequestBody CitaMedica cita) {
        return ResponseEntity.status(HttpStatus.CREATED).body(citaService.guardar(cita));
    }

    @PatchMapping("/{id}/estado")
    public CitaMedica cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String estado = body.getOrDefault("estado", "PROGRAMADA");
        return citaService.cambiarEstado(id, estado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        citaService.eliminar(id);
        return ResponseEntity.ok("Cita medica eliminada correctamente");
    }
}
