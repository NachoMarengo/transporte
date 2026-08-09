package com.transporte.colectivos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Viaje {
    private Long id;
    private Long colectivoId;
    private Long recorridoId;
    private LocalDateTime fechaHoraSalida;
    private EstadoViaje estado;
}
