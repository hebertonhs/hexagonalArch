package com.hoxagonal.example.hexagonalDemo.adapters.out.persistence.mapper;

import com.hoxagonal.example.hexagonalDemo.adapters.out.persistence.entity.PersonJpaEntity;
import com.hoxagonal.example.hexagonalDemo.domain.entity.Person;
import org.springframework.stereotype.Component;

@Component
public class PersonPersistenceMapper {

    public PersonJpaEntity toEntity(Person domain) {

        return PersonJpaEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .email(domain.getEmail())
                .build();
    }

    public Person toDomain(PersonJpaEntity entity) {

        return Person.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .build();
    }
}