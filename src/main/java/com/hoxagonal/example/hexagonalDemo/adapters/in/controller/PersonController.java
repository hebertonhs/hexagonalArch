package com.hoxagonal.example.hexagonalDemo.adapters.in.controller;

import com.hoxagonal.example.hexagonalDemo.adapters.in.web.dto.PersonRequestDTO;
import com.hoxagonal.example.hexagonalDemo.adapters.in.web.dto.PersonResponseDTO;
import com.hoxagonal.example.hexagonalDemo.adapters.in.web.mapper.PersonMapper;
import com.hoxagonal.example.hexagonalDemo.domain.ports.in.PersonUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
@Slf4j
public class PersonController {

    private final PersonUseCase service;
    private final PersonMapper mapper;

    @PostMapping
    public ResponseEntity<PersonResponseDTO> create(
            @Valid @RequestBody PersonRequestDTO request) {

        log.info("POST /persons");

        var person = service.create(mapper.toDomain(request));

        return ResponseEntity.ok(mapper.toResponse(person));
    }

    @GetMapping
    public ResponseEntity<List<PersonResponseDTO>> findAll() {

        log.info("GET /persons");

        var response = service.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<PersonResponseDTO> findById(
            @PathVariable Long id) {

        log.info("GET /persons/{}", id);

        var person = service.findById(id);

        return ResponseEntity.ok(mapper.toResponse(person));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id) {

        log.info("DELETE /persons/{}", id);

        service.delete(id);

        return ResponseEntity.ok("Registro removido com sucesso");
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody PersonRequestDTO request) {

        log.info("PUT /persons/{}", id);

        var person = service.update(id, mapper.toDomain(request));

        return ResponseEntity.ok(mapper.toResponse(person));
    }
}