package com.transporte.tramos.messaging;

import com.transporte.tramos.messaging.event.TramoEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class TramoEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public TramoEventProducer(KafkaTemplate<String, Object> kafkaTemplate,
                               @Value("${app.kafka.topics.tramos-eventos}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publicar(TramoEvent evento) {
        kafkaTemplate.send(topic, evento.getTramoId().toString(), evento);
    }
}
