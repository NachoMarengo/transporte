package com.transporte.pasajeros.messaging.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Evento publicado por pasajeros-service para solicitar a tramos-service
 * la resolucion de una ruta entre origen y destino.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudViajeEvent {
    private Long pasajeroId;
    private Long ciudadOrigenId;
    private Long ciudadDestinoId;
    private LocalDateTime timestamp;
}
