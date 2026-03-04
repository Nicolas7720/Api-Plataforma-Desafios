package com.plataforma.desafios.DTO.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record ChallengeResponseDTO(
        UUID id,
        String title,
        String description,
        boolean completed,
        LocalDateTime createdAt,
        LocalDateTime UpdatedAt,
        UUID userId

) {
}
