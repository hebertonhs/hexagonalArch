package com.hoxagonal.example.hexagonalDemo.adapters.out.repository;

import com.hoxagonal.example.hexagonalDemo.adapters.out.persistence.entity.PersonJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonJpaRepository
        extends JpaRepository<PersonJpaEntity, Long> {
}