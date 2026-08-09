package com.transporte.colectivos.repository;

import com.transporte.colectivos.model.Ciudad;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CiudadRepository extends JsonRepository<Ciudad, Long> {

    public CiudadRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/ciudades.json", Ciudad.class);
    }

    @Override
    protected Long getId(Ciudad entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Ciudad entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Ciudad> entidades) {
        return entidades.stream().mapToLong(Ciudad::getId).max().orElse(0L) + 1;
    }
}
