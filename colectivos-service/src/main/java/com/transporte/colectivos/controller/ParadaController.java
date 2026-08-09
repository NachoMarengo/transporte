package com.transporte.colectivos.controller;

import com.transporte.colectivos.model.Parada;
import com.transporte.colectivos.repository.ParadaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paradas")
public class ParadaController {

    private final ParadaRepository repository;

    public ParadaController(ParadaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Parada> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Parada> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Parada> crear(@RequestBody Parada parada) {
        parada.setId(null);
        return ResponseEntity.ok(repository.save(parada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Parada> actualizar(@PathVariable Long id, @RequestBody Parada parada) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        parada.setId(id);
        return ResponseEntity.ok(repository.save(parada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
