package com.transporte.pasajeros.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pasajero {
    private Long id;
    private Long ciudadOrigenId;
    private Long ciudadDestinoId;
    private EstadoPasajero estado;
    private LocalDateTime fechaCreacion;
}
