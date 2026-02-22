package com.plataforma.desafios.DTO.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDTO(
        @NotBlank(message = "O nome não pode estar em branco") String nome,
        @Email String email,
        @NotBlank(message = "A senha não pode estar em branco") String senha
) {
}
