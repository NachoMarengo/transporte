package com.transporte.colectivos.repository;

import com.transporte.colectivos.model.Parada;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ParadaRepository extends JsonRepository<Parada, Long> {

    public ParadaRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/paradas.json", Parada.class);
    }

    @Override
    protected Long getId(Parada entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Parada entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Parada> entidades) {
        return entidades.stream().mapToLong(Parada::getId).max().orElse(0L) + 1;
    }
}
