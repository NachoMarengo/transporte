package com.transporte.tramos.controller;

import com.transporte.tramos.messaging.TramoEventProducer;
import com.transporte.tramos.messaging.event.TramoEvent;
import com.transporte.tramos.model.EstadoTramo;
import com.transporte.tramos.model.Tramo;
import com.transporte.tramos.repository.TramoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tramos")
public class TramoController {

    private final TramoRepository repository;
    private final TramoEventProducer eventProducer;

    public TramoController(TramoRepository repository, TramoEventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    @GetMapping
    public List<Tramo> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tramo> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Tramo> crear(@RequestBody Tramo tramo) {
        tramo.setId(null);
        if (tramo.getEstado() == null) {
            tramo.setEstado(EstadoTramo.PENDIENTE);
        }
        Tramo guardado = repository.save(tramo);
        eventProducer.publicar(new TramoEvent(
                guardado.getId(), guardado.getPasajeroId(), "TRAMO_GENERADO",
                guardado.getEstado().name(), LocalDateTime.now()));
        return ResponseEntity.ok(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tramo> actualizar(@PathVariable Long id, @RequestBody Tramo tramo) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        tramo.setId(id);
        return ResponseEntity.ok(repository.save(tramo));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Tramo> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return repository.findById(id).map(tramo -> {
            EstadoTramo nuevoEstado = EstadoTramo.valueOf(body.get("estado"));
            tramo.setEstado(nuevoEstado);
            Tramo actualizado = repository.save(tramo);
            eventProducer.publicar(new TramoEvent(
                    actualizado.getId(), actualizado.getPasajeroId(), "ESTADO_CAMBIADO",
                    nuevoEstado.name(), LocalDateTime.now()));
            return ResponseEntity.ok(actualizado);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
