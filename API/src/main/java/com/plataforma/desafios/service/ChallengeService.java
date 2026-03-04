package com.plataforma.desafios.service;

import com.plataforma.desafios.DTO.request.ChallengeRequestDTO;
import com.plataforma.desafios.DTO.response.ChallengeResponseDTO;
import com.plataforma.desafios.mapper.ChallengeMapper;
import com.plataforma.desafios.model.Challenge;
import com.plataforma.desafios.model.User;
import com.plataforma.desafios.repository.ChallengeRepository;
import com.plataforma.desafios.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChallengeService {
    private final UserRepository userRepository;
    private final ChallengeRepository challengeRepository;
    private final ChallengeMapper challengeMapper;

    public ChallengeService(UserRepository userRepository, ChallengeRepository challengeRepository, ChallengeMapper challengeMapper) {
        this.userRepository = userRepository;
        this.challengeRepository = challengeRepository;
        this.challengeMapper = challengeMapper;
    }
    public ChallengeResponseDTO create(ChallengeRequestDTO dto){
        User user = userRepository.findById(dto.id()).orElseThrow(() -> new RuntimeException("Usuario não existe"));
        Challenge challenge = challengeMapper.toEntity(dto, user);
        challengeRepository.save(challenge);

        return challengeMapper.toDto(challenge);
    }
    public Page<ChallengeResponseDTO> findAll(Pageable pageable){
        return challengeRepository.findAll(pageable).map(challengeMapper::toDto);
    }
    public ChallengeResponseDTO findById(UUID id){
        Challenge challenge = challengeRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Desafio não encontrado!")
        );
        return challengeMapper.toDto(challenge);
    }
    public ChallengeResponseDTO update (UUID id, ChallengeRequestDTO dto){
        Challenge challenge = challengeRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Desafio não encontrado!")
        );
        challenge.setTitle(dto.title());
        challenge.setDescription(dto.description());
        challenge.setCompleted(dto.completed());

        challengeRepository.save(challenge);

        return challengeMapper.toDto(challenge);
    }

    public void delete (UUID id){
        challengeRepository.deleteById(id);
    }
}
