package com.transporte.tramos.repository;

import com.transporte.tramos.model.Conexion;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ConexionRepository extends JsonRepository<Conexion, Long> {

    public ConexionRepository(@Value("${app.storage.path}") String storagePath) {
        super(storagePath + "/conexiones.json", Conexion.class);
    }

    @Override
    protected Long getId(Conexion entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Conexion entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long nextId(List<Conexion> entidades) {
        return entidades.stream().mapToLong(Conexion::getId).max().orElse(0L) + 1;
    }
}
