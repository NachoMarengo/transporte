package com.transporte.colectivos.dto;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CiudadDTO {
	
    private Long id;
    private String nombre;
    private String provincia;
    private ArrayList<Integer> idsCiudadesVecinas;
    
}
