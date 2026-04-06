package com.hoxagonal.example.hexagonalDemo.domain.ports.in;

import com.hoxagonal.example.hexagonalDemo.domain.entity.Person;

import java.util.List;

public interface PersonUseCase {

    Person create(Person person);

    List<Person> findAll();

    Person findById(Long id);

    Person update(Long id, Person person);

    void delete(Long id);

}