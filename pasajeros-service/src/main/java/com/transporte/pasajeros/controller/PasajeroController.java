package com.transporte.pasajeros.controller;

import com.transporte.pasajeros.messaging.PasajeroEventProducer;
import com.transporte.pasajeros.messaging.event.PasajeroEvent;
import com.transporte.pasajeros.messaging.event.SolicitudViajeEvent;
import com.transporte.pasajeros.model.EstadoPasajero;
import com.transporte.pasajeros.model.Pasajero;
import com.transporte.pasajeros.repository.PasajeroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pasajeros")
public class PasajeroController {

    private final PasajeroRepository repository;
    private final PasajeroEventProducer eventProducer;

    public PasajeroController(PasajeroRepository repository, PasajeroEventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    @GetMapping
    public List<Pasajero> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pasajero> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pasajero> crear(@RequestBody Pasajero pasajero) {
        pasajero.setId(null);
        pasajero.setEstado(EstadoPasajero.ESPERANDO);
        pasajero.setFechaCreacion(LocalDateTime.now());
        Pasajero guardado = repository.save(pasajero);

        eventProducer.publicarEventoPasajero(new PasajeroEvent(
                guardado.getId(), "PASAJERO_GENERADO", guardado.getEstado().name(), LocalDateTime.now()));
        eventProducer.publicarSolicitudViaje(new SolicitudViajeEvent(
                guardado.getId(), guardado.getCiudadOrigenId(), guardado.getCiudadDestinoId(), LocalDateTime.now()));

        return ResponseEntity.ok(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pasajero> actualizar(@PathVariable Long id, @RequestBody Pasajero pasajero) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pasajero.setId(id);
        return ResponseEntity.ok(repository.save(pasajero));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Pasajero> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return repository.findById(id).map(pasajero -> {
            EstadoPasajero nuevoEstado = EstadoPasajero.valueOf(body.get("estado"));
            pasajero.setEstado(nuevoEstado);
            Pasajero actualizado = repository.save(pasajero);
            eventProducer.publicarEventoPasajero(new PasajeroEvent(
                    actualizado.getId(), "ESTADO_CAMBIADO", nuevoEstado.name(), LocalDateTime.now()));
            return ResponseEntity.ok(actualizado);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return repository.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
