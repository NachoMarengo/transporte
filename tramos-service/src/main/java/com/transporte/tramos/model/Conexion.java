package com.transporte.tramos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Conexion {
    private Long id;
    private Long ciudadOrigenId;
    private Long ciudadDestinoId;
    private Double distanciaKm;
}
