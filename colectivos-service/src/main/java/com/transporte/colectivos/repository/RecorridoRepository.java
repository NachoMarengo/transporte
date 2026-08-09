package com.transporte.colectivos.repository;

import com.transporte.colectivos.model.Recorrido;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RecorridoRepository extends JsonRepository<Recorrido, Long> {

    public RecorridoRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/recorridos.json", Recorrido.class);
    }

    @Override
    protected Long getId(Recorrido entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Recorrido entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Recorrido> entidades) {
        return entidades.stream().mapToLong(Recorrido::getId).max().orElse(0L) + 1;
    }
}
