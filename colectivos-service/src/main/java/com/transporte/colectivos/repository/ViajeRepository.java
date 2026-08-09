package com.transporte.colectivos.repository;

import com.transporte.colectivos.model.Viaje;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ViajeRepository extends JsonRepository<Viaje, Long> {

    public ViajeRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/viajes.json", Viaje.class);
    }

    @Override
    protected Long getId(Viaje entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Viaje entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Viaje> entidades) {
        return entidades.stream().mapToLong(Viaje::getId).max().orElse(0L) + 1;
    }
}
