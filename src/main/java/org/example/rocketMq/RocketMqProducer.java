package org.example.rocketMq;

import org.example.dto.BetSettlementDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class RocketMqProducer {
    private static final Logger log = LoggerFactory.getLogger(RocketMqProducer.class);

    private final MockRocketMqBus bus;

    public RocketMqProducer(MockRocketMqBus bus) {
        this.bus = bus;
    }

    public void send(BetSettlementDto dto) {
        log.info("[MOCK RocketMQ PRODUCER] topic=bet-settlements payload={}", dto);
        bus.publish(dto);
    }
}