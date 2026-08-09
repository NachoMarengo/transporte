package com.transporte.colectivos.messaging.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Evento publicado por colectivos-service para informar salidas,
 * llegadas y cambios de estado de un viaje.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ViajeEvent {
    private Long viajeId;
    private Long colectivoId;
    private Long recorridoId;
    private String tipoEvento;
    private LocalDateTime timestamp;
}
