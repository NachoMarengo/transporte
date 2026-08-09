package com.transporte.pasajeros.messaging;

import com.transporte.pasajeros.messaging.event.TramoEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Escucha los eventos de tramos-service para conocer cambios de estado
 * que afectan a un pasajero. La actualizacion del estado del pasajero
 * en base a estos eventos queda fuera del alcance de este generador de base.
 */
@Component
public class TramoEventListener {

    private static final Logger log = LoggerFactory.getLogger(TramoEventListener.class);

    @KafkaListener(topics = "${app.kafka.topics.tramos-eventos}", groupId = "${spring.kafka.consumer.group-id}")
    public void escuchar(TramoEvent evento) {
        log.info("Evento de tramo recibido: {}", evento);
    }
}
