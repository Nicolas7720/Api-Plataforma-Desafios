package com.plataforma.desafios.controller;

import com.plataforma.desafios.DTO.request.ChallengeRequestDTO;
import com.plataforma.desafios.DTO.response.ChallengeResponseDTO;
import com.plataforma.desafios.service.ChallengeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/challenges")
public class ChallengeController {
    private final ChallengeService service;

    public ChallengeController(ChallengeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ChallengeResponseDTO> create(@RequestBody ChallengeRequestDTO dto){
        ChallengeResponseDTO challengeResponseDTO = service.create(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(challengeResponseDTO);
    }
    @GetMapping
    public ResponseEntity<Page<ChallengeResponseDTO>> findAll(Pageable pageable){
        return ResponseEntity.ok(service.findAll(pageable));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ChallengeResponseDTO> findById(@PathVariable UUID id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChallengeResponseDTO> update(@PathVariable UUID id, @RequestBody ChallengeRequestDTO dto){
        return ResponseEntity.ok(service.update(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
