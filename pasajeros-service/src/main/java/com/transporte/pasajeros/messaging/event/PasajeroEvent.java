package com.transporte.pasajeros.messaging.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Evento publicado por pasajeros-service ante la generacion de un pasajero
 * o un cambio en su estado (esperando, viajando, finalizado).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PasajeroEvent {
    private Long pasajeroId;
    private String tipoEvento;
    private String estado;
    private LocalDateTime timestamp;
}
