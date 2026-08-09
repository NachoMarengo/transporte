package com.transporte.colectivos.messaging;

import com.transporte.colectivos.messaging.event.ViajeEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ViajeEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public ViajeEventProducer(KafkaTemplate<String, Object> kafkaTemplate,
                               @Value("${app.kafka.topics.viajes-eventos}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publicar(ViajeEvent evento) {
        kafkaTemplate.send(topic, evento.getViajeId().toString(), evento);
    }
}
