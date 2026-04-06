package com.hoxagonal.example.hexagonalDemo.adapters.in.web.mapper;

import com.hoxagonal.example.hexagonalDemo.adapters.in.web.dto.PersonRequestDTO;
import com.hoxagonal.example.hexagonalDemo.adapters.in.web.dto.PersonResponseDTO;
import com.hoxagonal.example.hexagonalDemo.domain.entity.Person;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public Person toDomain(PersonRequestDTO dto) {

        return Person.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
    }

    public PersonResponseDTO toResponse(Person person) {

        return PersonResponseDTO.builder()
                .id(person.getId())
                .name(person.getName())
                .email(person.getEmail())
                .build();
    }
}