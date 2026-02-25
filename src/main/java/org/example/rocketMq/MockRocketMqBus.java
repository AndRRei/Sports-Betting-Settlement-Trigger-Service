package org.example.rocketMq;

import org.example.dto.BetSettlementDto;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class MockRocketMqBus {
  private final BlockingQueue<BetSettlementDto> queue = new LinkedBlockingQueue<>();

  public void publish(BetSettlementDto dto) {
    queue.offer(dto);
  }

  public BetSettlementDto poll() {
    return queue.poll();
  }
}