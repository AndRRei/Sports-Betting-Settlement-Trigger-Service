package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.EventOutcomeDto;
import org.example.kafka.KafkaProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/event-outcomes")
public class EventOutcomeController {

  private final KafkaProducer producer;

  public EventOutcomeController(KafkaProducer producer) {
    this.producer = producer;
  }

  @PostMapping
  public ResponseEntity<Void> publish(@Valid @RequestBody EventOutcomeDto dto) {
    producer.publishEventOutcome(dto);
    return ResponseEntity.accepted().build();
  }
}