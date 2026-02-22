package com.plataforma.desafios.mapper;

import com.plataforma.desafios.DTO.request.UserRequestDTO;
import com.plataforma.desafios.DTO.response.UserResponseDTO;
import com.plataforma.desafios.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRequestDTO dto){
        return User.builder()
                .nome(dto.nome())
                .senha(dto.senha())
                .email(dto.email())
                .build();
    }

    public UserResponseDTO toDto(User user){
        return new UserResponseDTO(
                user.getId(),
                user.getNome(),
                user.getEmail(),
                user.getPontuacaoTotal(),
                user.getCargo(),
                user.getCreatedAt()
        );
    }
}
