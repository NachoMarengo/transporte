package com.transporte.colectivos.controller;

import com.transporte.colectivos.model.Linea;
import com.transporte.colectivos.repository.LineaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lineas")
public class LineaController {

    private final LineaRepository repository;

    public LineaController(LineaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Linea> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Linea> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Linea> crear(@RequestBody Linea linea) {
        linea.setId(null);
        return ResponseEntity.ok(repository.save(linea));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Linea> actualizar(@PathVariable Long id, @RequestBody Linea linea) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        linea.setId(id);
        return ResponseEntity.ok(repository.save(linea));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
