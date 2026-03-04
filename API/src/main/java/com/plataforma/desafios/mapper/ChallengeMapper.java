package com.plataforma.desafios.mapper;

import com.plataforma.desafios.DTO.request.ChallengeRequestDTO;
import com.plataforma.desafios.DTO.response.ChallengeResponseDTO;
import com.plataforma.desafios.model.Challenge;
import com.plataforma.desafios.model.User;
import org.springframework.stereotype.Component;

@Component
public class ChallengeMapper {
    public Challenge toEntity (ChallengeRequestDTO dto, User user){
        return Challenge.builder()
                .title(dto.title())
                .description(dto.description())
                .completed(dto.completed())
                .user(user)
                .build();
    }
    public ChallengeResponseDTO toDto (Challenge challenge){
        return new ChallengeResponseDTO(
                challenge.getId(),
                challenge.getTitle(),
                challenge.getDescription(),
                challenge.isCompleted(),
                challenge.getCreatedAt(),
                challenge.getUpdatedAt(),
                challenge.getUser().getId()
        );
    }
}
