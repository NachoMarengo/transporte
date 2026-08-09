package com.transporte.tramos.repository;

import com.transporte.tramos.model.Tramo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TramoRepository extends JsonRepository<Tramo, Long> {

    public TramoRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/tramos.json", Tramo.class);
    }

    @Override
    protected Long getId(Tramo entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Tramo entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Tramo> entidades) {
        return entidades.stream().mapToLong(Tramo::getId).max().orElse(0L) + 1;
    }
}
