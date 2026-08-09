package com.transporte.pasajeros.messaging;

import com.transporte.pasajeros.messaging.event.PasajeroEvent;
import com.transporte.pasajeros.messaging.event.SolicitudViajeEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PasajeroEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topicPasajeros;
    private final String topicSolicitudesViaje;

    public PasajeroEventProducer(KafkaTemplate<String, Object> kafkaTemplate,
                                  @Value("${app.kafka.topics.pasajeros-eventos}") String topicPasajeros,
                                  @Value("${app.kafka.topics.solicitudes-viaje}") String topicSolicitudesViaje) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicPasajeros = topicPasajeros;
        this.topicSolicitudesViaje = topicSolicitudesViaje;
    }

    public void publicarEventoPasajero(PasajeroEvent evento) {
        kafkaTemplate.send(topicPasajeros, evento.getPasajeroId().toString(), evento);
    }

    public void publicarSolicitudViaje(SolicitudViajeEvent evento) {
        kafkaTemplate.send(topicSolicitudesViaje, evento.getPasajeroId().toString(), evento);
    }
}
