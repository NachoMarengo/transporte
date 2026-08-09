package com.transporte.tramos.messaging;

import com.transporte.tramos.messaging.event.SolicitudViajeEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Escucha las solicitudes de viaje publicadas por pasajeros-service.
 * La resolucion de la ruta y su division en tramos queda fuera del
 * alcance de este generador de base.
 */
@Component
public class SolicitudViajeListener {

    private static final Logger log = LoggerFactory.getLogger(SolicitudViajeListener.class);

    @KafkaListener(topics = "${app.kafka.topics.solicitudes-viaje}", groupId = "${spring.kafka.consumer.group-id}")
    public void escuchar(SolicitudViajeEvent evento) {
        log.info("Solicitud de viaje recibida: {}", evento);
    }
}
