package org.example.service;


import org.example.domain.Bet;
import org.example.domain.BetStatus;
import org.example.dto.BetSettlementDto;
import org.example.dto.EventOutcomeDto;
import org.example.repository.BetRepository;
import org.example.rocketMq.RocketMqProducer;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BetSettlementService {

  private final BetRepository betRepository;
  private final RocketMqProducer rocketMqProducer;

  public BetSettlementService(BetRepository betRepository, RocketMqProducer rocketMqProducer) {
    this.betRepository = betRepository;
    this.rocketMqProducer = rocketMqProducer;
  }

  public void handleOutcome(EventOutcomeDto outcome) {
    List<Bet> bets = betRepository.findByEventIdAndStatus(outcome.eventId(), BetStatus.OPEN);
    for (Bet bet : bets) {
      boolean isWin = bet.getEventWinnerId().equals(outcome.eventWinnerId());
      BigDecimal payout = isWin ? bet.getBetAmount().multiply(BigDecimal.valueOf(2)) : BigDecimal.ZERO;

      BetSettlementDto settlement = new BetSettlementDto(
              bet.getBetId(),
              bet.getUserId(),
              bet.getEventId(),
              isWin,
              payout
      );

      // Publish to RocketMQ topic (mocked by logging + in-memory bus)
      rocketMqProducer.send(settlement);
    }

  }
}