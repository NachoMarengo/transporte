package com.transporte.colectivos.repository;

import com.transporte.colectivos.model.Linea;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LineaRepository extends JsonRepository<Linea, Long> {

    public LineaRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/lineas.json", Linea.class);
    }

    @Override
    protected Long getId(Linea entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Linea entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Linea> entidades) {
        return entidades.stream().mapToLong(Linea::getId).max().orElse(0L) + 1;
    }
}
