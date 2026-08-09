package com.transporte.colectivos.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio generico que persiste una lista de entidades en un archivo JSON.
 * Cada servicio mantiene sus propios archivos, sin acceso a los de otros servicios.
 */
public abstract class JsonRepository<T, ID> {

    private final ObjectMapper objectMapper;
    private final File file;
    private final Class<T> type;

    protected JsonRepository(String filePath, Class<T> type) {
        this.objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
        this.file = new File(filePath);
        this.type = type;
        initFile();
    }

    protected abstract ID getId(T entity);

    protected abstract void setId(T entity, ID id);

    protected abstract ID nextId(List<T> entidades);

    public List<T> findAll() {
        return readAll();
    }

    public Optional<T> findById(ID id) {
        return readAll().stream()
                .filter(entidad -> id.equals(getId(entidad)))
                .findFirst();
    }

    public T save(T entity) {
        List<T> entidades = readAll();
        if (getId(entity) == null) {
            setId(entity, nextId(entidades));
            entidades.add(entity);
        } else {
            entidades.removeIf(existing -> getId(entity).equals(getId(existing)));
            entidades.add(entity);
        }
        writeAll(entidades);
        return entity;
    }

    public boolean deleteById(ID id) {
        List<T> entidades = readAll();
        boolean removed = entidades.removeIf(entidad -> id.equals(getId(entidad)));
        if (removed) {
            writeAll(entidades);
        }
        return removed;
    }

    private void initFile() {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        if (!file.exists()) {
            writeAll(new ArrayList<>());
        }
    }

    private List<T> readAll() {
        try {
            if (file.length() == 0) {
                return new ArrayList<>();
            }
            CollectionType listType = objectMapper.getTypeFactory().constructCollectionType(List.class, type);
            return objectMapper.readValue(file, listType);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer el archivo de datos: " + file, e);
        }
    }

    private void writeAll(List<T> entidades) {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, entidades);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo escribir el archivo de datos: " + file, e);
        }
    }
}
