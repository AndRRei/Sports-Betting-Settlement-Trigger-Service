package org.example.kafka;

import org.example.dto.EventOutcomeDto;
import org.example.service.BetSettlementService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private final BetSettlementService settlementService;

    public KafkaConsumer(BetSettlementService settlementService) {
        this.settlementService = settlementService;
    }

    @KafkaListener(topics = "${app.kafka.topics.eventOutcomes}", groupId = "settlement-trigger-service")
    public void onEventOutcome(EventOutcomeDto outcome) {
        settlementService.handleOutcome(outcome);
    }
}