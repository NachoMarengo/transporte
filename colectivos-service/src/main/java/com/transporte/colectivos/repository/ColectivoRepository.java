package com.transporte.colectivos.repository;

import com.transporte.colectivos.model.Colectivo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ColectivoRepository extends JsonRepository<Colectivo, Long> {

    public ColectivoRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/colectivos.json", Colectivo.class);
    }

    @Override
    protected Long getId(Colectivo entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Colectivo entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Colectivo> entidades) {
        return entidades.stream().mapToLong(Colectivo::getId).max().orElse(0L) + 1;
    }
}
