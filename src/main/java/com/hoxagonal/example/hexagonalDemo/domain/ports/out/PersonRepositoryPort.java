package com.hoxagonal.example.hexagonalDemo.domain.ports.out;

import com.hoxagonal.example.hexagonalDemo.domain.entity.Person;

import java.util.List;
import java.util.Optional;

public interface PersonRepositoryPort {

    Person save(Person person);

    List<Person> findAll();

    Optional<Person> findById(Long id);

    void delete(Long id);

}