package com.transporte.colectivos.controller;

import com.transporte.colectivos.model.Colectivo;
import com.transporte.colectivos.repository.ColectivoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colectivos")
public class ColectivoController {

    private final ColectivoRepository repository;

    public ColectivoController(ColectivoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Colectivo> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Colectivo> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Colectivo> crear(@RequestBody Colectivo colectivo) {
        colectivo.setId(null);
        return ResponseEntity.ok(repository.save(colectivo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Colectivo> actualizar(@PathVariable Long id, @RequestBody Colectivo colectivo) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        colectivo.setId(id);
        return ResponseEntity.ok(repository.save(colectivo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
