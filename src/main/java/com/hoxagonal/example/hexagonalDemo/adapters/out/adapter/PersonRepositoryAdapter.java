package com.hoxagonal.example.hexagonalDemo.adapters.out.adapter;

import com.hoxagonal.example.hexagonalDemo.adapters.out.persistence.mapper.PersonPersistenceMapper;
import com.hoxagonal.example.hexagonalDemo.adapters.out.repository.PersonJpaRepository;
import com.hoxagonal.example.hexagonalDemo.application.exception.ResourceNotFoundException;
import com.hoxagonal.example.hexagonalDemo.domain.entity.Person;
import com.hoxagonal.example.hexagonalDemo.domain.ports.out.PersonRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class PersonRepositoryAdapter
        implements PersonRepositoryPort {

    private final PersonJpaRepository repository;
    private final PersonPersistenceMapper mapper;

    @Override
    public Person save(Person person) {

        log.info("Saving person into database: {}", person.getEmail());

        var entity = mapper.toEntity(person);

        var savedEntity = repository.save(entity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    public List<Person> findAll() {

        log.info("Fetching all persons from database");

        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Person> findById(Long id) {

        log.info("Searching person by id: {}", id);

        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public void delete(Long id) {

        log.info("Deleting person {}", id);

        repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Registro não encontrado"));

        repository.deleteById(id);
    }
}