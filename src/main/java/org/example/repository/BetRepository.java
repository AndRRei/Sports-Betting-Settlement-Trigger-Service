package org.example.repository;

import org.example.domain.Bet;
import org.example.domain.BetStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BetRepository extends JpaRepository<Bet, String> {
  List<Bet> findByEventIdAndStatus(String eventId, BetStatus status);
}