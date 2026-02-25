package org.example.dto;

import jakarta.validation.constraints.NotBlank;

public record EventOutcomeDto(
        @NotBlank String eventId,
        @NotBlank String eventName,
        @NotBlank String eventWinnerId
) {
}