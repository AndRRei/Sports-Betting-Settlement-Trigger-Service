package org.example.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "bet")
public class Bet {

  @Id
  @Column(name = "bet_id", nullable = false)
  private String betId;

  @Column(name = "user_id", nullable = false)
  private String userId;

  @Column(name = "event_id", nullable = false)
  private String eventId;

  @Column(name = "event_market_id", nullable = false)
  private String eventMarketId;

  @Column(name = "event_winner_id", nullable = false)
  private String eventWinnerId;

  @Column(name = "bet_amount", nullable = false, precision = 19, scale = 2)
  private BigDecimal betAmount;

  @Setter
  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private BetStatus status = BetStatus.OPEN;

}