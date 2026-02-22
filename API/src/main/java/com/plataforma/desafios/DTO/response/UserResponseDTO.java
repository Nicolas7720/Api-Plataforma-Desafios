package com.plataforma.desafios.DTO.response;

import com.plataforma.desafios.enums.Role;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String nome,
        String email,
        int pontuacaoTotal,
        Role cargo,
        LocalDateTime createdAt
) {
}
