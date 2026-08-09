package com.transporte.colectivos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Linea {
    private Long id;
    private String nombre;
    private Long ciudadOrigenId;
    private Long ciudadDestinoId;
}
