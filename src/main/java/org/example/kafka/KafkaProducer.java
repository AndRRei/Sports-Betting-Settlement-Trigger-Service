package org.example.kafka;

import org.example.dto.EventOutcomeDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {

    private final KafkaTemplate<String, EventOutcomeDto> kafkaTemplate;
    private final String topic;

    public KafkaProducer(
            KafkaTemplate<String, EventOutcomeDto> kafkaTemplate,
            @Value("${app.kafka.topics.eventOutcomes}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publishEventOutcome(EventOutcomeDto dto) {
        // key = eventId => stable partitioning per event
        kafkaTemplate.send(topic, dto.eventId(), dto);
    }
}