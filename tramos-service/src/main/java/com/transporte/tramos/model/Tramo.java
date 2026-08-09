package com.transporte.tramos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tramo {
    private Long id;
    private Long pasajeroId;
    private Long ciudadOrigenId;
    private Long ciudadDestinoId;
    private Integer orden;
    private EstadoTramo estado;
}
