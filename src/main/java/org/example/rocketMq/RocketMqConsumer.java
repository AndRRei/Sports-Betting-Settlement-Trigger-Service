package org.example.rocketMq;


import org.example.domain.Bet;
import org.example.domain.BetStatus;
import org.example.dto.BetSettlementDto;
import org.example.repository.BetRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class RocketMqConsumer {
  private static final Logger log = LoggerFactory.getLogger(RocketMqConsumer.class);

  private final MockRocketMqBus bus;
  private final BetRepository betRepository;

  public RocketMqConsumer(MockRocketMqBus bus, BetRepository betRepository) {
    this.bus = bus;
    this.betRepository = betRepository;
  }

  @Scheduled(fixedDelay = 500)
  @Transactional
  public void poll() {
    BetSettlementDto dto;
    while ((dto = bus.poll()) != null) {
      log.info("[MOCK RocketMQ CONSUMER] topic=bet-settlements settling={}", dto);

      var opt = betRepository.findById(dto.betId());
      if (opt.isEmpty()) {
        throw new IllegalStateException("Bet not found: " + dto.betId());
      }
      Bet bet = opt.get();

      if (bet.getStatus() == BetStatus.SETTLED) {
        log.info("[MOCK RocketMQ CONSUMER] betId={} already SETTLED - skipping", dto.betId());
        continue;
      }

      bet.setStatus(BetStatus.SETTLED);

      log.info("[MOCK RocketMQ CONSUMER] betId={} settled. isWin={} payout={}",
              dto.betId(), dto.isWin(), dto.payoutAmount());
    }
  }
}