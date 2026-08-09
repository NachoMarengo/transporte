package com.transporte.pasajeros.messaging.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Representacion local del evento publicado por tramos-service.
 * Se usa solo para deserializar los mensajes recibidos por Kafka.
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
