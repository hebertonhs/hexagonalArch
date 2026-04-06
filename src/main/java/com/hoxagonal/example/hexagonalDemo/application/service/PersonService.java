package com.hoxagonal.example.hexagonalDemo.application.service;

import com.hoxagonal.example.hexagonalDemo.application.exception.ResourceNotFoundException;
import com.hoxagonal.example.hexagonalDemo.domain.entity.Person;
import com.hoxagonal.example.hexagonalDemo.domain.ports.in.PersonUseCase;
import com.hoxagonal.example.hexagonalDemo.domain.ports.out.PersonRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class PersonService
        implements PersonUseCase {

    private final PersonRepositoryPort repository;

    @Override
    public Person create(Person person) {

        log.info("Saving person {}", person);

        return repository.save(person);
    }

    @Override
    public List<Person> findAll() {

        log.info("Fetching all persons");

        return repository.findAll();
    }

    @Override
    public Person findById(Long id) {

        log.info("Fetching person {}", id);

        return repository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Person not found")
                );
    }

    @Override
    public Person update(Long id, Person person) {

        log.info("Updating person {}", id);

        var existing = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Person not found"));

        existing.setName(person.getName());
        existing.setEmail(person.getEmail());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {

        log.info("Deleting person {}", id);

        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Person not found"));

        repository.delete(id);
    }

}