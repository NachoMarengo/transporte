package com.transporte.tramos.controller;

import com.transporte.tramos.model.Conexion;
import com.transporte.tramos.repository.ConexionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conexiones")
public class ConexionController {

    private final ConexionRepository repository;

    public ConexionController(ConexionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Conexion> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Conexion> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Conexion> crear(@RequestBody Conexion conexion) {
        conexion.setId(null);
        return ResponseEntity.ok(repository.save(conexion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Conexion> actualizar(@PathVariable Long id, @RequestBody Conexion conexion) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        conexion.setId(id);
        return ResponseEntity.ok(repository.save(conexion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
