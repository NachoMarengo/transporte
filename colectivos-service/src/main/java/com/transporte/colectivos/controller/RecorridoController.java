package com.transporte.colectivos.controller;

import com.transporte.colectivos.model.Recorrido;
import com.transporte.colectivos.repository.RecorridoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recorridos")
public class RecorridoController {

    private final RecorridoRepository repository;

    public RecorridoController(RecorridoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Recorrido> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recorrido> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Recorrido> crear(@RequestBody Recorrido recorrido) {
        recorrido.setId(null);
        return ResponseEntity.ok(repository.save(recorrido));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recorrido> actualizar(@PathVariable Long id, @RequestBody Recorrido recorrido) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        recorrido.setId(id);
        return ResponseEntity.ok(repository.save(recorrido));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
