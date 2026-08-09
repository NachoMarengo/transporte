package com.transporte.colectivos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Parada {
    private Long id;
    private Long ciudadId;
    private String nombre;
}
