package com.transporte.colectivos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Colectivo {
    private Long id;
    private String patente;
    private Integer capacidad;
    private Long lineaId;
    private EstadoColectivo estado;
}
