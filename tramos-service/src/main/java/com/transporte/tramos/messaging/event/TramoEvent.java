package com.transporte.tramos.messaging.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Evento publicado por tramos-service para informar la generacion de un
 * tramo y sus cambios de estado.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TramoEvent {
    private Long tramoId;
    private Long pasajeroId;
    private String tipoEvento;
    private String estado;
    private LocalDateTime timestamp;
}
