package com.transporte.colectivos.controller;

import com.transporte.colectivos.messaging.ViajeEventProducer;
import com.transporte.colectivos.messaging.event.ViajeEvent;
import com.transporte.colectivos.model.EstadoViaje;
import com.transporte.colectivos.model.Viaje;
import com.transporte.colectivos.repository.ViajeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/viajes")
public class ViajeController {

    private final ViajeRepository repository;
    private final ViajeEventProducer eventProducer;

    public ViajeController(ViajeRepository repository, ViajeEventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    @GetMapping
    public List<Viaje> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Viaje> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Viaje> crear(@RequestBody Viaje viaje) {
        viaje.setId(null);
        Viaje guardado = repository.save(viaje);
        eventProducer.publicar(new ViajeEvent(
                guardado.getId(), guardado.getColectivoId(), guardado.getRecorridoId(),
                "VIAJE_PROGRAMADO", LocalDateTime.now()));
        return ResponseEntity.ok(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Viaje> actualizar(@PathVariable Long id, @RequestBody Viaje viaje) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        viaje.setId(id);
        return ResponseEntity.ok(repository.save(viaje));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Viaje> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return repository.findById(id).map(viaje -> {
            EstadoViaje nuevoEstado = EstadoViaje.valueOf(body.get("estado"));
            viaje.setEstado(nuevoEstado);
            Viaje actualizado = repository.save(viaje);
            eventProducer.publicar(new ViajeEvent(
                    actualizado.getId(), actualizado.getColectivoId(), actualizado.getRecorridoId(),
                    nuevoEstado.name(), LocalDateTime.now()));
            return ResponseEntity.ok(actualizado);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
