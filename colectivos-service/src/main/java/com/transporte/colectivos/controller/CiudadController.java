package com.transporte.colectivos.controller;

import com.transporte.colectivos.model.Ciudad;
import com.transporte.colectivos.services.CiudadServices;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ciudades")
public class CiudadController {

    private final CiudadServices service;

    public CiudadController(CiudadServices service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Ciudad>> listar() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ciudad> obtener(@PathVariable Long id) {

        Ciudad ciudad = service.get(id);

        if (ciudad == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ciudad);
    }

    @PostMapping
    public ResponseEntity<Ciudad> crear(@RequestBody Ciudad ciudad) {

        // El ID lo genera el sistema
        ciudad.setId(null);

        Ciudad resultado = service.validarCrear(ciudad);

        if (resultado == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(resultado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ciudad> actualizar(
            @PathVariable Long id,
            @RequestBody Ciudad ciudad) {

        Ciudad resultado = service.update(id, ciudad);

        if (resultado == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(resultado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Ciudad> eliminar(@PathVariable Long id) {

        Ciudad resultado = service.delete(id);

        if (resultado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resultado);
    }
}