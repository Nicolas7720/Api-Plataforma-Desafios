package com.plataforma.desafios.service;

import com.plataforma.desafios.DTO.request.UserRequestDTO;
import com.plataforma.desafios.DTO.response.UserResponseDTO;
import com.plataforma.desafios.mapper.UserMapper;
import com.plataforma.desafios.model.User;
import com.plataforma.desafios.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    public UserService(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public UserResponseDTO create(UserRequestDTO dto){
        if(repository.existsByEmail(dto.email())){
            throw new RuntimeException("Email já cadastrado!");
        }

        User user = mapper.toEntity(dto);
        User save = repository.save(user);

        return mapper.toDto(save);
    }

    public Page<UserResponseDTO> findAll(Pageable pageable){
        return repository.findAll(pageable).map(mapper::toDto);
    }

    public UserResponseDTO findById(UUID id){
        User user = repository.findById(id).orElseThrow(() -> new RuntimeException("Usúario não encontrado"));
        return mapper.toDto(user);
    }

    public UserResponseDTO update(UserRequestDTO dto, UUID id){
        User user = repository.findById(id).orElseThrow(() -> new RuntimeException("Usúario não encontrado"));

        if(!user.getEmail().equals(dto.email()) && repository.existsByEmail(dto.email())){
            throw new RuntimeException("Email já cadastrado!");
        }

        user.setNome(dto.nome());
        user.setEmail(dto.email());
        user.setSenha(dto.senha());

        User updated = repository.save(user);

        return mapper.toDto(updated);
    }
    public void delete(UUID id){
        repository.deleteById(id);
    }
}
