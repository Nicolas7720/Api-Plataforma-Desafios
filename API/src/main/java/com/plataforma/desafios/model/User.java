package com.plataforma.desafios.model;

import com.plataforma.desafios.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user")
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, name = "name")
    private String nome;

    @Email
    @Column(nullable = false, unique = true, name = "email")
    private String email;

    @Column(nullable = false, name = "password")
    private String senha;

    @Column(name = "pontuacao_total")
    private int pontuacaoTotal;

    @Enumerated(value = EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role cargo;

    @CreatedDate
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}
