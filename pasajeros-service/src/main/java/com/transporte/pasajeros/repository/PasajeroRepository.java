package com.transporte.pasajeros.repository;

import com.transporte.pasajeros.model.Pasajero;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PasajeroRepository extends JsonRepository<Pasajero, Long> {

    public PasajeroRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/pasajeros.json", Pasajero.class);
    }

    @Override
    protected Long getId(Pasajero entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Pasajero entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Pasajero> entidades) {
        return entidades.stream().mapToLong(Pasajero::getId).max().orElse(0L) + 1;
    }
}
