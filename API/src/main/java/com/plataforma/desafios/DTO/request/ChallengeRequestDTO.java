package com.plataforma.desafios.DTO.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ChallengeRequestDTO(
        @NotBlank(message = "Deve possuir um titulo")
        String title,
        String description,
        @NotNull(message = "Deve ser informado se foi completo")
        boolean completed,
        @NotNull(message = "O id é requerido")
        UUID id) {
}
