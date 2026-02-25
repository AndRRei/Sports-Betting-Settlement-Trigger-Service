package org.example.dto;

import java.math.BigDecimal;

public record BetSettlementDto(
        String betId,
        String userId,
        String eventId,
        boolean isWin,
        BigDecimal payoutAmount
) {
}