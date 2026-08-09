package com.transporte.tramos.messaging.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Representacion local del evento publicado por pasajeros-service.
 * Se usa solo para deserializar los mensajes recibidos por Kafka.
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
