package com.transporte.colectivos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.transporte.colectivos.model.Ciudad;
import com.transporte.colectivos.repository.CiudadRepository;

@Service
public class CiudadServices {

	private final CiudadRepository repository;

	public CiudadServices(CiudadRepository repository) {
		this.repository = repository;
	}

	public Ciudad validarCrear(Ciudad ciudad) {

		if (ciudad == null) {
			return null;
		}

		if (ciudad.getId() < 0) {
			return null;
		}

		if (ciudad.getNombre() == null || ciudad.getNombre().isBlank()) {
			return null;
		}

		if (ciudad.getProvincia() == null || ciudad.getProvincia().isBlank()) {
			return null;
		}

		repository.save(ciudad);

		return ciudad;
	}

	public Ciudad get(Long id) {

		if (id == null || id < 0) {
			return null;
		}

		Optional<Ciudad> ciudad = repository.findById(id);

		if (ciudad.isEmpty()) {
			return null;
		}

		return ciudad.get();
	}

	// GET TODOS
	public List<Ciudad> getAll() {
		return repository.findAll();
	}

	public Ciudad update(Long id, Ciudad ciudad) {

	    if (id == null || id < 0) {
	        return null;
	    }

	    if (ciudad == null) {
	        return null;
	    }

	    if (ciudad.getNombre() == null || ciudad.getNombre().isBlank()) {
	        return null;
	    }

	    if (ciudad.getProvincia() == null || ciudad.getProvincia().isBlank()) {
	        return null;
	    }

	    // Verificar que la ciudad exista
	    Optional<Ciudad> ciudadExistente = repository.findById(id);

	    if (ciudadExistente.isEmpty()) {
	        return null;
	    }

	    // Verificar ciudades vecinas
	    if (ciudad.getIdsCiudadesVecinas() != null) {

	        for (Integer idVecina : ciudad.getIdsCiudadesVecinas()) {

	            if (idVecina == null || idVecina < 0) {
	                return null;
	            }

	            // Una ciudad no puede ser vecina de sí misma
	            if (idVecina.longValue() == id) {
	                return null;
	            }

	            // La ciudad vecina debe existir
	            Optional<Ciudad> ciudadVecina = repository.findById(idVecina.longValue());

	            if (ciudadVecina.isEmpty()) {
	                return null;
	            }
	        }
	    }

	    Ciudad ciudadActualizar = ciudadExistente.get();

	    ciudadActualizar.setNombre(ciudad.getNombre());
	    ciudadActualizar.setProvincia(ciudad.getProvincia());
	    ciudadActualizar.setIdsCiudadesVecinas(
	        ciudad.getIdsCiudadesVecinas()
	    );

	    return repository.save(ciudadActualizar);
	}

	// DELETE
	public Ciudad delete(Long id) {

		if (id == null || id < 0) {
			return null;
		}

		Optional<Ciudad> ciudad = repository.findById(id);

		if (ciudad.isEmpty()) {
			return null;
		}

		repository.deleteById(id);

		return ciudad.get();
	}

}
